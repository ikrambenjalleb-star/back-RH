
package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.Condidature;
import com.infotike.rh_backend.Entity.Recrutement;
import com.infotike.rh_backend.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CondidatureRepository extends JpaRepository<Condidature, Long> {

    List<Condidature> findByCandidat(UserInfo candidat);

    List<Condidature> findByRecrutement(Recrutement recrutement);

    boolean existsByCandidatAndRecrutement(UserInfo candidat, Recrutement recrutement);
}