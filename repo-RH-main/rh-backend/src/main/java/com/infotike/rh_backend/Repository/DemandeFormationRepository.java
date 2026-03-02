package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DemandeFormationRepository extends JpaRepository<DemandeFormation, Long> {

    @Query("SELECT d FROM DemandeFormation d " +
            "LEFT JOIN FETCH d.user " +
            "LEFT JOIN FETCH d.formation " +
            "ORDER BY d.dateDemande DESC")
    List<DemandeFormation> findAllWithDetails();

    List<DemandeFormation> findByUser(UserInfo user);

    List<DemandeFormation> findByStatut(StatutDemande statut);
}