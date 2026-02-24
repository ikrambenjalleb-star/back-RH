package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.*;
import com.infotike.rh_backend.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CondidatureServiceImpl implements CondidatureService {

    private final CondidatureRepository candidatureRepository;
    private final UserInfoRepository userRepository;
    private final RecrutementRepository recrutementRepository;

    @Override
    public Condidature postuler(Long candidatId,
    Long recrutementId,
    MultipartFile cv,
    MultipartFile lettreMotivation) {

        try {

            // 1️⃣ Récupérer candidat
            UserInfo candidat = userRepository.findById(candidatId)
                    .orElseThrow(() -> new RuntimeException("Candidat non trouvé"));

            // 2️⃣ Récupérer recrutement
            Recrutement recrutement = recrutementRepository.findById(recrutementId)
                    .orElseThrow(() -> new RuntimeException("Offre non trouvée"));

            // 3️⃣ Empêcher double candidature
            if (candidatureRepository.existsByCandidatAndRecrutement(candidat, recrutement)) {
                throw new RuntimeException("Vous avez déjà postulé à cette offre");
            }

            // 4️⃣ Vérifier fichiers
            if (cv.isEmpty() || lettreMotivation.isEmpty()) {
                throw new RuntimeException("CV ou lettre de motivation manquant");
            }

            // 5️⃣ Créer dossier uploads
            String uploadDir = "uploads/";
            Files.createDirectories(Paths.get(uploadDir));

            // 6️⃣ Générer noms uniques
            String cvName = System.currentTimeMillis() + "_" + cv.getOriginalFilename();
            String lettreName = System.currentTimeMillis() + "_" + lettreMotivation.getOriginalFilename();

            Path cvPath = Paths.get(uploadDir + cvName);
            Path lettrePath = Paths.get(uploadDir + lettreName);

            // 7️⃣ Sauvegarder fichiers
            Files.write(cvPath, cv.getBytes());
            Files.write(lettrePath, lettreMotivation.getBytes());

            // 8️⃣ Créer candidature
            Condidature candidature = new Condidature();
            candidature.setCandidat(candidat);
            candidature.setRecrutement(recrutement);
            candidature.setDateCandidature(LocalDate.now());
            candidature.setStatut(StatutCandidature.EN_ATTENTE);
            candidature.setCvPath(cvName);
            candidature.setLettreMotivationPath(lettreName);

            // 9️⃣ Save DB
            return candidatureRepository.save(candidature);

        } catch (IOException e) {
            throw new RuntimeException("Erreur upload fichiers", e);
        }
    }

    @Override
    public List<Condidature> getToutes() {
        return candidatureRepository.findAll();
    }

    @Override
    public Optional<Condidature> getById(Long id) {
        return candidatureRepository.findById(id);
    }

    @Override
    public List<Condidature> getParCandidat(Long candidatId) {
        UserInfo candidat = userRepository.findById(candidatId)
                .orElseThrow(() -> new RuntimeException("Candidat non trouvé"));

        return candidatureRepository.findByCandidat(candidat);
    }

    @Override
    public List<Condidature> getParRecrutement(Long recrutementId) {
        Recrutement recrutement = recrutementRepository.findById(recrutementId)
                .orElseThrow(() -> new RuntimeException("Offre non trouvée"));

        return candidatureRepository.findByRecrutement(recrutement);
    }

    @Override
    public Condidature changerStatut(Long id, String statut) {

        Condidature candidature = candidatureRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidature non trouvée"));

        candidature.setStatut(StatutCandidature.valueOf(statut.toUpperCase()));

        return candidatureRepository.save(candidature);
    }

    @Override
    public void delete(Long id) {
        candidatureRepository.deleteById(id);
    }
}