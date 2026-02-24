package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.Departement;

import java.util.List;

public interface DepartementService {

    Departement createDepartement(Departement departement);

    List<Departement> getAllDepartements();

    Departement getDepartementById(Long id);

    Departement updateDepartement(Long id, Departement departement);

    void deleteDepartement(Long id);
}