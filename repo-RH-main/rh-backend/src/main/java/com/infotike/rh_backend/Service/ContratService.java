package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Contrat;
import com.infotike.rh_backend.Entity.UserInfo;

import java.util.List;
import java.util.Optional;

public interface ContratService {

    Contrat creerContrat(Long userId, Contrat contrat);

    List<Contrat> getTousLesContrats();

    Optional<Contrat> getContratById(Long id);

    List<Contrat> getContratsParUser(UserInfo user);

    Contrat updateContrat(Long id, Contrat contrat);

    void deleteContrat(Long id);
}