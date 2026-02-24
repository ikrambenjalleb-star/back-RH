package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartementRepository extends JpaRepository<Departement, Long> {

    Optional<Departement> findByNom(String nom);

    boolean existsByNom(String nom);
}