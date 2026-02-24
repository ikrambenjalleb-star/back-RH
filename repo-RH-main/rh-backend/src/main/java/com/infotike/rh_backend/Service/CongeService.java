package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Conge;

import java.util.List;
import java.util.Optional;

public interface CongeService {

    Conge createConge(Conge conge, Long userId);

    List<Conge> getAllConges();

    Optional<Conge> getCongeById(Long id);

    Conge updateConge(Long id, Conge updatedConge);

    void deleteConge(Long id);

    List<Conge> getCongesByUser(Long userId);
}