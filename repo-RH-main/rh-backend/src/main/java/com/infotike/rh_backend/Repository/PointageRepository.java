package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.Pointage;
import com.infotike.rh_backend.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PointageRepository extends JpaRepository<Pointage, Long> {

    // Tous les pointages d'un employé
    List<Pointage> findByUser(UserInfo user);

    // Pointages d'un employé pour une date donnée
    List<Pointage> findByUserAndDate(UserInfo user, LocalDate date);
}