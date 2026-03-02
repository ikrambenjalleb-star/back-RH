package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Conge;
import java.util.List;
import java.util.Optional;

public interface CongeService {
    Conge           soumettreDemandeConge(Long userId, Conge conge);
    List<Conge>     getAllConges();
    List<Conge>     getDemandesEnAttente();
    Conge           changerStatut(Long id, String statut, String commentaire);
    void            modifierSolde(Long userId, Integer nouveauSolde);
    void            crediterTousLesEmployes(); // ← ajouté
    Optional<Conge> getCongeById(Long id);
    List<Conge>     getCongesByUserId(Long userId);
    void            deleteConge(Long id);
    void initialiserSoldeDepuisEmbauche(Long userId);
    void initialiserTousLesSoldes();
}