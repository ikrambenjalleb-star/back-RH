package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Departement;
import com.infotike.rh_backend.Repository.DepartementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartementServiceImpl implements DepartementService {

    private final DepartementRepository departementRepository;

    // ==============================
    // ✅ CREATE
    // ==============================
    @Override
    public Departement createDepartement(Departement departement) {
        return departementRepository.save(departement);
    }

    // ==============================
    // ✅ GET ALL
    // ==============================
    @Override
    public List<Departement> getAllDepartements() {
        return departementRepository.findAll();
    }

    // ==============================
    // ✅ GET BY ID
    // ==============================
    @Override
    public Departement getDepartementById(Long id) {
        return departementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departement not found"));
    }

    // ==============================
    // ✅ UPDATE (PATCH PARTIEL PROPRE)
    // ==============================
    @Override
    public Departement updateDepartement(Long id, Departement updatedDepartement) {

        Departement existing = departementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departement not found"));

        if (updatedDepartement.getNom() != null)
            existing.setNom(updatedDepartement.getNom());

        if (updatedDepartement.getDescription() != null)
            existing.setDescription(updatedDepartement.getDescription());

        return departementRepository.save(existing);
    }

    // ==============================
    // ✅ DELETE
    // ==============================
    @Override
    public void deleteDepartement(Long id) {

        if (!departementRepository.existsById(id))
            throw new RuntimeException("Departement not found");

        departementRepository.deleteById(id);
    }
}