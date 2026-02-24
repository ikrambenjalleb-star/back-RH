package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.EvolutionCarriere;
import com.infotike.rh_backend.Entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface EvolutionCarriereRepository extends JpaRepository<EvolutionCarriere, Long> {

    List<EvolutionCarriere> findByUserIdOrderByDateChangementDesc(Long userId);

    boolean existsByUserIdAndNouveauRole(Long userId, RoleName role);

    Long countByUserId(Long userId);

    //-----------------------------------------
    // STATISTIQUES PAR ROLE
    //-----------------------------------------
    @Query("""
           SELECT e.nouveauRole, COUNT(e)
           FROM EvolutionCarriere e
           WHERE e.dateChangement BETWEEN :debut AND :fin
           GROUP BY e.nouveauRole
           """)
    List<Object[]> countEvolutionsByRoleAndPeriod(LocalDate debut, LocalDate fin);
}