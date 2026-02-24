package com.infotike.rh_backend.Repository;

import com.infotike.rh_backend.Entity.Contrat;
import com.infotike.rh_backend.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContratRepository extends JpaRepository<Contrat, Long> {

    List<Contrat> findByUser(UserInfo user);

}