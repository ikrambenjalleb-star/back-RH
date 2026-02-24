package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.Recrutement;
import com.infotike.rh_backend.Entity.StatutRecrutement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecrutementRepository extends JpaRepository<Recrutement, Long> {

    List<Recrutement> findByStatut(StatutRecrutement statut);
}