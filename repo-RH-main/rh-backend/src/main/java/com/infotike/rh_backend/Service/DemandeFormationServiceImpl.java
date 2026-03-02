package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.*;
import com.infotike.rh_backend.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DemandeFormationServiceImpl implements DemandeFormationService {

    private final DemandeFormationRepository demandeRepo;
    private final UserInfoRepository         userRepo;
    private final FormationRepository        formationRepo;

    @Override
    public DemandeFormation soumettreDemande(Long userId, Long formationId, String motif) {
        UserInfo user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        Formation formation = formationRepo.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation introuvable"));

        // Vérifie si déjà participant
        if (formation.getParticipants() != null &&
                formation.getParticipants().stream()
                        .anyMatch(p -> p.getId().equals(userId)))
            throw new RuntimeException("Vous êtes déjà participant à cette formation");

        // Vérifie si demande EN_ATTENTE ou APPROUVE existe déjà
        // (autorise re-soumission si REFUSE)
        boolean demandeActiveExiste = demandeRepo.findByUser(user).stream()
                .filter(d -> d.getFormation().getId().equals(formationId))
                .anyMatch(d -> d.getStatut() == StatutDemande.EN_ATTENTE
                        || d.getStatut() == StatutDemande.APPROUVE);

        if (demandeActiveExiste)
            throw new RuntimeException("Vous avez déjà une demande active pour cette formation");

        DemandeFormation demande = new DemandeFormation();
        demande.setUser(user);
        demande.setFormation(formation);
        demande.setMotif(motif);
        demande.setStatut(StatutDemande.EN_ATTENTE);
        demande.setDateDemande(LocalDate.now());

        return demandeRepo.save(demande);
    }

    @Override
    public List<DemandeFormation> getAllDemandes() {
        return demandeRepo.findAllWithDetails();
    }

    @Override
    public List<DemandeFormation> getDemandesByUser(Long userId) {
        UserInfo user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));
        return demandeRepo.findByUser(user);
    }

    @Override
    public List<DemandeFormation> getDemandesEnAttente() {
        return demandeRepo.findByStatut(StatutDemande.EN_ATTENTE);
    }

    @Override
    public DemandeFormation changerStatut(Long id, String statut, String commentaire) {
        DemandeFormation demande = demandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        StatutDemande nouveauStatut = StatutDemande.valueOf(statut);
        demande.setStatut(nouveauStatut);

        if (commentaire != null && !commentaire.isBlank())
            demande.setCommentaireAdmin(commentaire);

        if (nouveauStatut == StatutDemande.APPROUVE) {
            Formation formation = demande.getFormation();
            if (formation.getParticipants() == null)
                formation.setParticipants(new ArrayList<>());

            boolean dejaParticipant = formation.getParticipants()
                    .stream().anyMatch(p -> p.getId().equals(demande.getUser().getId()));

            if (!dejaParticipant) {
                formation.getParticipants().add(demande.getUser());
                formationRepo.save(formation);
            }
        }

        if (nouveauStatut == StatutDemande.REFUSE) {
            Formation formation = demande.getFormation();
            if (formation.getParticipants() != null) {
                formation.getParticipants()
                        .removeIf(p -> p.getId().equals(demande.getUser().getId()));
                formationRepo.save(formation);
            }
        }

        return demandeRepo.save(demande);
    }

    @Override
    public void deleteDemande(Long id) {
        demandeRepo.deleteById(id);
    }
}