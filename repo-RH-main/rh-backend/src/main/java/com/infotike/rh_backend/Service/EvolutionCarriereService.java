package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.EvolutionCarriere;
import com.infotike.rh_backend.Entity.RoleName;

import java.time.LocalDate;
import java.util.List;

public interface EvolutionCarriereService {

    EvolutionCarriere enregistrerChangementRole(
            Long userId,
            RoleName nouveauRole,
            String motif);

    List<EvolutionCarriere> getAllEvolutions();

    EvolutionCarriere getEvolutionById(Long id);

    List<EvolutionCarriere> getHistoriqueUtilisateur(Long userId);

    boolean aDejaEuRole(Long userId, RoleName role);

    RoleName getRoleALaDate(Long userId, LocalDate date);

    EvolutionCarriere updateMotif(Long id, String motif);

    void deleteEvolution(Long id);

    Long countEvolutionsByUser(Long userId);
}