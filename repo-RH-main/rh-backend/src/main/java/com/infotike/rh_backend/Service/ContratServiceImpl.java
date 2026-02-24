package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Contrat;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Repository.ContratRepository;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements ContratService {

    private final ContratRepository contratRepository;
    private final UserInfoRepository userRepository;

    @Override
    public Contrat creerContrat(Long userId, Contrat contrat) {

        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé"));

        contrat.setUser(user);
        contrat.setDateCreation(LocalDate.now());

        return contratRepository.save(contrat);
    }

    @Override
    public List<Contrat> getTousLesContrats() {
        return contratRepository.findAll();
    }

    @Override
    public Optional<Contrat> getContratById(Long id) {
        return contratRepository.findById(id);
    }

    @Override
    public List<Contrat> getContratsParUser(UserInfo user) {
        return contratRepository.findByUser(user);
    }

    @Override
    public Contrat updateContrat(Long id, Contrat updated) {

        Contrat existing = contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));

        if (updated.getTypeContrat() != null)
            existing.setTypeContrat(updated.getTypeContrat());

        if (updated.getDateDebut() != null)
            existing.setDateDebut(updated.getDateDebut());

        if (updated.getDateFin() != null)
            existing.setDateFin(updated.getDateFin());

        if (updated.getSalaire() != null)
            existing.setSalaire(updated.getSalaire());

        if (updated.getConditions() != null)
            existing.setConditions(updated.getConditions());

        return contratRepository.save(existing);
    }

    @Override
    public void deleteContrat(Long id) {

        if (!contratRepository.existsById(id)) {
            throw new RuntimeException("Contrat non trouvé");
        }

        contratRepository.deleteById(id);
    }
}