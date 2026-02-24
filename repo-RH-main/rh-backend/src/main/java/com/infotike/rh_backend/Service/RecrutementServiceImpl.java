package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.*;
import com.infotike.rh_backend.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecrutementServiceImpl implements RecrutementService {

    private final RecrutementRepository recrutementRepository;
    private final UserInfoRepository userRepository;
    private final DepartementRepository departementRepository;

    @Override
    public Recrutement creerRecrutement(Long rhId, Long departementId, Recrutement recrutement) {

        UserInfo rh = userRepository.findById(rhId)
                .orElseThrow(() -> new RuntimeException("RH non trouvé"));

        Departement departement = departementRepository.findById(departementId)
                .orElseThrow(() -> new RuntimeException("Département non trouvé"));

        recrutement.setUser(rh);
        recrutement.setDepartement(departement);
        recrutement.setDatePublication(LocalDate.now());
        recrutement.setStatut(StatutRecrutement.OUVERT);

        return recrutementRepository.save(recrutement);
    }

    @Override
    public List<Recrutement> getTous() {
        return recrutementRepository.findAll();
    }

    @Override
    public Optional<Recrutement> getById(Long id) {
        return recrutementRepository.findById(id);
    }

    @Override
    public Recrutement update(Long id, Recrutement updated) {

        Recrutement existing = recrutementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recrutement non trouvé"));

        if (updated.getPoste() != null)
            existing.setPoste(updated.getPoste());

        if (updated.getDescription() != null)
            existing.setDescription(updated.getDescription());

        if (updated.getExperienceMin() != null)
            existing.setExperienceMin(updated.getExperienceMin());

        if (updated.getTypeContrat() != null)
            existing.setTypeContrat(updated.getTypeContrat());

        return recrutementRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!recrutementRepository.existsById(id))
            throw new RuntimeException("Recrutement non trouvé");

        recrutementRepository.deleteById(id);
    }

    @Override
    public Recrutement changerStatut(Long id, String statut) {

        Recrutement recrutement = recrutementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recrutement non trouvé"));

        recrutement.setStatut(StatutRecrutement.valueOf(statut.toUpperCase()));

        return recrutementRepository.save(recrutement);
    }
}