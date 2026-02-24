package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Pointage;
import com.infotike.rh_backend.Entity.UserInfo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PointageService {

    Pointage creerPointage(Long userId, Pointage pointage);

    List<Pointage> getTousLesPointages();

    Optional<Pointage> getPointageById(Long id);

    List<Pointage> getPointagesParUser(UserInfo user);

    List<Pointage> getPointagesParUserEtDate(UserInfo user, LocalDate date);

    Pointage updatePointage(Long id, Pointage pointage);

    void deletePointage(Long id);
}