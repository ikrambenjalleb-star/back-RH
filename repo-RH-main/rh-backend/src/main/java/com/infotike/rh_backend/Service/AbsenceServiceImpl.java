package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Absence;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Repository.AbsenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AbsenceServiceImpl implements AbsenceService {

    private final AbsenceRepository absenceRepository;

    @Override
    public Absence ajouterAbsence(Absence absence) {
        // Calcul automatique du nombre de jours
        if (absence.getDateDebut() != null && absence.getDateFin() != null) {
            int jours = (int) (absence.getDateFin().toEpochDay() - absence.getDateDebut().toEpochDay() + 1);
            absence.setNombreJours(jours);
        }
        return absenceRepository.save(absence);
    }

    @Override
    public List<Absence> getAllAbsences() {
        return absenceRepository.findAll();
    }

    @Override
    public Optional<Absence> getAbsenceById(Long id) {
        return absenceRepository.findById(id);
    }

    @Override
    public Absence updateAbsence(Long id, Absence updatedAbsence) {
        Absence existing = absenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Absence not found"));

        if (updatedAbsence.getDateDebut() != null)
            existing.setDateDebut(updatedAbsence.getDateDebut());

        if (updatedAbsence.getDateFin() != null)
            existing.setDateFin(updatedAbsence.getDateFin());

        if (updatedAbsence.getType() != null)
            existing.setType(updatedAbsence.getType());

        if (updatedAbsence.getUser() != null)
            existing.setUser(updatedAbsence.getUser());

        // Recalculer nombre de jours
        if (existing.getDateDebut() != null && existing.getDateFin() != null) {
            int jours = (int) (existing.getDateFin().toEpochDay() - existing.getDateDebut().toEpochDay() + 1);
            existing.setNombreJours(jours);
        }

        return absenceRepository.save(existing);
    }

    @Override
    public void deleteAbsence(Long id) {
        if (!absenceRepository.existsById(id)) {
            throw new RuntimeException("Absence not found");
        }
        absenceRepository.deleteById(id);
    }

    @Override
    public List<Absence> getAbsencesParUser(UserInfo user) {
        return absenceRepository.findByUser(user);
    }
}