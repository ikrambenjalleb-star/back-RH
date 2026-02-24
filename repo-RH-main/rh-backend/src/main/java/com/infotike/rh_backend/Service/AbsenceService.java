package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Absence;
import com.infotike.rh_backend.Entity.UserInfo;

import java.util.List;
import java.util.Optional;

public interface AbsenceService {

    // Ajouter une absence
    Absence ajouterAbsence(Absence absence);

    // Récupérer toutes les absences
    List<Absence> getAllAbsences();

    // Récupérer une absence par son ID
    Optional<Absence> getAbsenceById(Long id);

    // Mettre à jour partiellement une absence
    Absence updateAbsence(Long id, Absence updatedAbsence);

    // Supprimer une absence
    void deleteAbsence(Long id);

    // Récupérer les absences d’un employé
    List<Absence> getAbsencesParUser(UserInfo user);
}