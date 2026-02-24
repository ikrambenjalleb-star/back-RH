package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Formation;
import com.infotike.rh_backend.Service.FormationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/formations")
@CrossOrigin("*")
public class FormationController {

    private final FormationService formationService;

    public FormationController(FormationService formationService) {
        this.formationService = formationService;
    }

    // CREATE
    @PostMapping
    public Formation createFormation(@RequestBody Formation formation) {
        return formationService.createFormation(formation);
    }

    // READ ALL
    @GetMapping
    public List<Formation> getAllFormations() {
        return formationService.getAllFormations();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Formation getFormationById(@PathVariable Long id) {
        return formationService.getFormationById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Formation updateFormation(@PathVariable Long id,
                                     @RequestBody Formation formation) {
        return formationService.updateFormation(id, formation);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteFormation(@PathVariable Long id) {
        formationService.deleteFormation(id);
    }
}
