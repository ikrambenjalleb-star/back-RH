package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Condidature;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface CondidatureService {

    Condidature postuler(
            Long candidatId,
            Long recrutementId,
            MultipartFile cv,
            MultipartFile lettreMotivation
    );

    List<Condidature> getToutes();

    Optional<Condidature> getById(Long id);

    List<Condidature> getParCandidat(Long candidatId);

    List<Condidature> getParRecrutement(Long recrutementId);

    Condidature changerStatut(Long id, String statut);

    void delete(Long id);
}