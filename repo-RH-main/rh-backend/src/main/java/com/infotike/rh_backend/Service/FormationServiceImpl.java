package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Formation;
import com.infotike.rh_backend.Repository.FormationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormationServiceImpl implements FormationService {

    private final FormationRepository formationRepository;

    public FormationServiceImpl(FormationRepository formationRepository) {
        this.formationRepository = formationRepository;
    }

    // CREATE
    @Override
    public Formation createFormation(Formation formation) {
        return formationRepository.save(formation);
    }

    // READ ALL
    @Override
    public List<Formation> getAllFormations() {
        return formationRepository.findAll();
    }

    // READ BY ID
    @Override
    public Formation getFormationById(Long id) {
        return formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + id));
    }

    // UPDATE
    @Override
    public Formation updateFormation(Long id, Formation formation) {

        Formation existing = getFormationById(id);

        existing.setTitre(formation.getTitre());
        existing.setDescription(formation.getDescription());
        existing.setType(formation.getType());
        existing.setDateDebut(formation.getDateDebut());
        existing.setDateFin(formation.getDateFin());
        existing.setOrganisme(formation.getOrganisme());
        existing.setCout(formation.getCout());
        existing.setDateCreation(formation.getDateCreation());

        return formationRepository.save(existing);
    }

    // DELETE
    @Override
    public void deleteFormation(Long id) {
        formationRepository.deleteById(id);
    }
}
