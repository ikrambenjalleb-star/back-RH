package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CongeRepository extends JpaRepository<Conge, Long> {

    @Query("SELECT c FROM Conge c LEFT JOIN FETCH c.user ORDER BY c.dateDemande DESC")
    List<Conge> findAllWithUser();

    List<Conge> findByUser(UserInfo user);
    List<Conge> findByStatut(StatutConge statut);
}