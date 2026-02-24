package com.infotike.rh_backend.Repository;
import com.infotike.rh_backend.Entity.Absence;
import com.infotike.rh_backend.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {

    List<Absence> findByUser(UserInfo user);

    List<Absence> findByUserAndDateDebutBetween(
            UserInfo user,
            LocalDate start,
            LocalDate end
    );
}