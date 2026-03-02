package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Pointage;
import java.util.List;
import java.util.Optional;

public interface PointageService {
    Pointage      pointerEntree(Long userId);           // employé pointe entrée
    Pointage      pointerSortie(Long userId);           // employé pointe sortie
    List<Pointage> getAllPointages();                   // admin voit tout
    List<Pointage> getPointagesDuJour();               // admin voit aujourd'hui
    List<Pointage> getPointagesByUser(Long userId);    // historique employé
    Optional<Pointage> getPointageById(Long id);
    void          deletePointage(Long id);
}