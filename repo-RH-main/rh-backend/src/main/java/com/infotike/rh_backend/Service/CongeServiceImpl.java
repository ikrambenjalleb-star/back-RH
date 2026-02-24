package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Conge;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Repository.CongeRepository;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CongeServiceImpl implements CongeService {

    private final CongeRepository congeRepository;
    private final UserInfoRepository userInfoRepository;

    @Override
    public Conge createConge(Conge conge, Long userId) {

        UserInfo user = userInfoRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        conge.setUser(user);
        conge.setDateDemande(LocalDate.now());

        return congeRepository.save(conge);
    }

    @Override
    public List<Conge> getAllConges() {
        return congeRepository.findAll();
    }

    @Override
    public Optional<Conge> getCongeById(Long id) {
        return congeRepository.findById(id);
    }

    @Override
    public Conge updateConge(Long id, Conge updatedConge) {

        Conge existing = congeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conge not found"));

        if (updatedConge.getType() != null)
            existing.setType(updatedConge.getType());

        if (updatedConge.getDateDebut() != null)
            existing.setDateDebut(updatedConge.getDateDebut());

        if (updatedConge.getDateFin() != null)
            existing.setDateFin(updatedConge.getDateFin());

        return congeRepository.save(existing);
    }

    @Override
    public void deleteConge(Long id) {

        if (!congeRepository.existsById(id)) {
            throw new RuntimeException("Conge not found");
        }

        congeRepository.deleteById(id);
    }

    @Override
    public List<Conge> getCongesByUser(Long userId) {

        UserInfo user = userInfoRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return congeRepository.findByUser(user);
    }
}