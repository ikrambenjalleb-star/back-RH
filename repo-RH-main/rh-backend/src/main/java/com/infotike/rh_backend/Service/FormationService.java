package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Formation;

import java.util.List;

public interface FormationService {

    Formation createFormation(Formation formation);

    List<Formation> getAllFormations();

    Formation getFormationById(Long id);

    Formation updateFormation(Long id, Formation formation);

    void deleteFormation(Long id);
}
