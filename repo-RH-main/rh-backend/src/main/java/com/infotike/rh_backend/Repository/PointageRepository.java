package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.Pointage;
import com.infotike.rh_backend.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PointageRepository extends JpaRepository<Pointage, Long> {

    @Query("SELECT p FROM Pointage p LEFT JOIN FETCH p.user ORDER BY p.date DESC, p.heureEntree DESC")
    List<Pointage> findAllWithUser();

    List<Pointage> findByUser(UserInfo user);

    List<Pointage> findByDate(LocalDate date);

    Optional<Pointage> findByUserAndDate(UserInfo user, LocalDate date);

    List<Pointage> findByUserOrderByDateDesc(UserInfo user);

    @Query("SELECT p FROM Pointage p WHERE p.date BETWEEN :debut AND :fin ORDER BY p.date DESC")
    List<Pointage> findByPeriode(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);
}