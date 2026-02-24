package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.EvolutionCarriere;
import com.infotike.rh_backend.Entity.RoleName;
import com.infotike.rh_backend.Service.EvolutionCarriereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/evolutions-carriere")
@CrossOrigin(origins = "*")
public class EvolutionCarriereController {

    @Autowired
    private EvolutionCarriereService evolutionService;

    //---------------------------------------------
    // CHANGER ROLE
    //---------------------------------------------
    @PostMapping("/changement-role")
    public ResponseEntity<?> changerRole(
            @RequestParam Long userId,
            @RequestParam RoleName nouveauRole,
            @RequestParam(required = false) String motif) {

        try {
            EvolutionCarriere evolution =
                    evolutionService.enregistrerChangementRole(
                            userId,
                            nouveauRole,
                            motif
                    );

            return ResponseEntity.ok(evolution);

        } catch (RuntimeException e) {
            return buildError(e.getMessage());
        }
    }

    //---------------------------------------------
    // GET ALL
    //---------------------------------------------
    @GetMapping
    public ResponseEntity<List<EvolutionCarriere>> getAll() {
        return ResponseEntity.ok(evolutionService.getAllEvolutions());
    }

    //---------------------------------------------
    // GET BY ID
    //---------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(
                    evolutionService.getEvolutionById(id)
            );
        } catch (RuntimeException e) {
            return buildError(e.getMessage());
        }
    }

    //---------------------------------------------
    // HISTORIQUE UTILISATEUR
    //---------------------------------------------
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> historique(@PathVariable Long userId) {
        try {
            return ResponseEntity.ok(
                    evolutionService.getHistoriqueUtilisateur(userId)
            );
        } catch (RuntimeException e) {
            return buildError(e.getMessage());
        }
    }

    //---------------------------------------------
    // ROLE A UNE DATE
    //---------------------------------------------
    @GetMapping("/user/{userId}/role")
    public ResponseEntity<?> roleALaDate(
            @PathVariable Long userId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        RoleName role =
                evolutionService.getRoleALaDate(userId, date);

        Map<String, Object> response = new HashMap<>();
        response.put("role", role);

        return ResponseEntity.ok(response);
    }

    //---------------------------------------------
    // UPDATE MOTIF
    //---------------------------------------------
    @PutMapping("/{id}/motif")
    public ResponseEntity<?> updateMotif(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {

        try {
            String motif = body.get("motif");

            return ResponseEntity.ok(
                    evolutionService.updateMotif(id, motif)
            );

        } catch (RuntimeException e) {
            return buildError(e.getMessage());
        }
    }

    //---------------------------------------------
    // DELETE
    //---------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        evolutionService.deleteEvolution(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Suppression réussie");

        return ResponseEntity.ok(response);
    }

    //---------------------------------------------
    // COUNT EVOLUTIONS USER
    //---------------------------------------------
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<?> count(@PathVariable Long userId) {

        Long count =
                evolutionService.countEvolutionsByUser(userId);

        Map<String, Long> response = new HashMap<>();
        response.put("total", count);

        return ResponseEntity.ok(response);
    }

    //---------------------------------------------
    // ERROR BUILDER
    //---------------------------------------------
    private ResponseEntity<Map<String, String>> buildError(String msg) {

        Map<String, String> error = new HashMap<>();
        error.put("error", msg);

        return ResponseEntity.badRequest().body(error);
    }
}