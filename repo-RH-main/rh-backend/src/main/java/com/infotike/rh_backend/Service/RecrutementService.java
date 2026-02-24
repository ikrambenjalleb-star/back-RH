package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Recrutement;

import java.util.List;
import java.util.Optional;

public interface RecrutementService {

    Recrutement creerRecrutement(Long rhId, Long departementId, Recrutement recrutement);

    List<Recrutement> getTous();

    Optional<Recrutement> getById(Long id);

    Recrutement update(Long id, Recrutement recrutement);

    void delete(Long id);

    Recrutement changerStatut(Long id, String statut);
}