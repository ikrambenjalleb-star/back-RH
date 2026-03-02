package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.DemandeFormation;
import java.util.List;

public interface DemandeFormationService {
    DemandeFormation       soumettreDemande(Long userId, Long formationId, String motif);
    List<DemandeFormation> getAllDemandes();
    List<DemandeFormation> getDemandesByUser(Long userId);
    List<DemandeFormation> getDemandesEnAttente();
    DemandeFormation       changerStatut(Long id, String statut, String commentaire);
    void                   deleteDemande(Long id);
}