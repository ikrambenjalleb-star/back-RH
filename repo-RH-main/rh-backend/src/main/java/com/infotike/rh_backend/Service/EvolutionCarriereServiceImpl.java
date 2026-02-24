package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.EvolutionCarriere;
import com.infotike.rh_backend.Entity.RoleName;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Repository.EvolutionCarriereRepository;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class EvolutionCarriereServiceImpl implements EvolutionCarriereService {

    @Autowired
    private EvolutionCarriereRepository evolutionRepository;

    @Autowired
    private UserInfoRepository userRepository;

    //---------------------------------------------
    @Override
    public EvolutionCarriere enregistrerChangementRole(
            Long userId,
            RoleName nouveauRole,
            String motif) {

        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        RoleName ancienRole = user.getRole();

        if (ancienRole == nouveauRole) {
            throw new RuntimeException("Le rôle est identique");
        }

        EvolutionCarriere evolution = new EvolutionCarriere();
        evolution.setDateChangement(LocalDate.now());
        evolution.setAncienRole(ancienRole);
        evolution.setNouveauRole(nouveauRole);
        evolution.setMotif(motif);
        evolution.setUser(user);

        user.setRole(nouveauRole);
        userRepository.save(user);

        return evolutionRepository.save(evolution);
    }

    //---------------------------------------------
    @Override
    public List<EvolutionCarriere> getAllEvolutions() {
        return evolutionRepository.findAll();
    }

    //---------------------------------------------
    @Override
    public EvolutionCarriere getEvolutionById(Long id) {
        return evolutionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evolution non trouvée"));
    }

    //---------------------------------------------
    @Override
    public List<EvolutionCarriere> getHistoriqueUtilisateur(Long userId) {
        return evolutionRepository.findByUserIdOrderByDateChangementDesc(userId);
    }

    //---------------------------------------------
    @Override
    public boolean aDejaEuRole(Long userId, RoleName role) {
        return evolutionRepository.existsByUserIdAndNouveauRole(userId, role);
    }

    //---------------------------------------------
    @Override
    public RoleName getRoleALaDate(Long userId, LocalDate date) {

        List<EvolutionCarriere> evolutions =
                evolutionRepository.findByUserIdOrderByDateChangementDesc(userId);

        return evolutions.stream()
                .filter(e -> !e.getDateChangement().isAfter(date))
                .findFirst()
                .map(EvolutionCarriere::getNouveauRole)
                .orElse(null);
    }

    //---------------------------------------------
    @Override
    public EvolutionCarriere updateMotif(Long id, String motif) {
        EvolutionCarriere evolution = getEvolutionById(id);
        evolution.setMotif(motif);
        return evolutionRepository.save(evolution);
    }

    //---------------------------------------------
    @Override
    public void deleteEvolution(Long id) {
        evolutionRepository.deleteById(id);
    }

    //---------------------------------------------
    @Override
    public Long countEvolutionsByUser(Long userId) {
        return evolutionRepository.countByUserId(userId);
    }
}