package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Pointage;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Repository.PointageRepository;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PointageServiceImpl implements PointageService {

    private final PointageRepository pointageRepository;
    private final UserInfoRepository userRepository;

    @Override
    public Pointage creerPointage(Long userId, Pointage pointage) {

        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé"));

        pointage.setUser(user);

        // Si date ou heure null → on met maintenant
        if (pointage.getDate() == null) {
            pointage.setDate(LocalDate.now());
        }

        if (pointage.getHeure() == null) {
            pointage.setHeure(LocalTime.now());
        }

        return pointageRepository.save(pointage);
    }

    @Override
    public List<Pointage> getTousLesPointages() {
        return pointageRepository.findAll();
    }

    @Override
    public Optional<Pointage> getPointageById(Long id) {
        return pointageRepository.findById(id);
    }

    @Override
    public List<Pointage> getPointagesParUser(UserInfo user) {
        return pointageRepository.findByUser(user);
    }

    @Override
    public List<Pointage> getPointagesParUserEtDate(UserInfo user, LocalDate date) {
        return pointageRepository.findByUserAndDate(user, date);
    }

    @Override
    public Pointage updatePointage(Long id, Pointage updated) {

        Pointage existing = pointageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pointage non trouvé"));

        if (updated.getDate() != null)
            existing.setDate(updated.getDate());

        if (updated.getHeure() != null)
            existing.setHeure(updated.getHeure());

        if (updated.getType() != null)
            existing.setType(updated.getType());

        return pointageRepository.save(existing);
    }

    @Override
    public void deletePointage(Long id) {

        if (!pointageRepository.existsById(id)) {
            throw new RuntimeException("Pointage non trouvé");
        }

        pointageRepository.deleteById(id);
    }
}