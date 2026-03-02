package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.*;
import com.infotike.rh_backend.Repository.PointageRepository;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import com.infotike.rh_backend.Service.PointageService;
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
    private final UserInfoRepository     userRepository;

    private static final LocalTime HEURE_LIMITE = LocalTime.of(8, 0); // 08:00

    // ── Employé pointe son ENTRÉE ──
    @Override
    public Pointage pointerEntree(Long userId) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        LocalDate today = LocalDate.now();
        LocalTime now   = LocalTime.now().withSecond(0).withNano(0);

        // Vérifie si un pointage existe déjà pour aujourd'hui
        Optional<Pointage> existant = pointageRepository.findByUserAndDate(user, today);
        if (existant.isPresent()) {
            throw new RuntimeException("Vous avez déjà pointé l'entrée aujourd'hui");
        }

        Pointage pointage = new Pointage();
        pointage.setUser(user);
        pointage.setDate(today);
        pointage.setHeureEntree(now);
        pointage.setStatut(StatutPointage.EN_COURS);

        // Calcul retard
        if (now.isAfter(HEURE_LIMITE)) {
            pointage.setRetard(true);
            int retardMin = (int) java.time.Duration.between(HEURE_LIMITE, now).toMinutes();
            pointage.setMinutesRetard(retardMin);
        } else {
            pointage.setRetard(false);
            pointage.setMinutesRetard(0);
        }

        return pointageRepository.save(pointage);
    }

    // ── Employé pointe sa SORTIE ──
    @Override
    public Pointage pointerSortie(Long userId) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        LocalDate today = LocalDate.now();
        LocalTime now   = LocalTime.now().withSecond(0).withNano(0);

        Pointage pointage = pointageRepository.findByUserAndDate(user, today)
                .orElseThrow(() -> new RuntimeException("Aucune entrée enregistrée aujourd'hui"));

        if (pointage.getHeureSortie() != null) {
            throw new RuntimeException("Vous avez déjà pointé la sortie aujourd'hui");
        }

        pointage.setHeureSortie(now);
        pointage.setStatut(StatutPointage.TERMINE);

        // Calcul durée travaillée en minutes
        int duree = (int) java.time.Duration.between(
                pointage.getHeureEntree(), now
        ).toMinutes();
        pointage.setDureeMinutes(duree);

        return pointageRepository.save(pointage);
    }

    @Override
    public List<Pointage> getAllPointages() {
        return pointageRepository.findAllWithUser();
    }

    @Override
    public List<Pointage> getPointagesDuJour() {
        return pointageRepository.findByDate(LocalDate.now());
    }

    @Override
    public List<Pointage> getPointagesByUser(Long userId) {
        UserInfo user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));
        return pointageRepository.findByUserOrderByDateDesc(user);
    }

    @Override
    public Optional<Pointage> getPointageById(Long id) {
        return pointageRepository.findById(id);
    }

    @Override
    public void deletePointage(Long id) {
        pointageRepository.deleteById(id);
    }
}