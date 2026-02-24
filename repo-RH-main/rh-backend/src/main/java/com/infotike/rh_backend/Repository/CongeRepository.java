package com.infotike.rh_backend.Repository;
import com.infotike.rh_backend.Entity.Conge;
import com.infotike.rh_backend.Entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CongeRepository extends JpaRepository<Conge, Long> {

    // Tous les congés d’un employé
    List<Conge> findByUser(UserInfo user);

}
