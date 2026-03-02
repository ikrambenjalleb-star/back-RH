package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Pointage;
import com.infotike.rh_backend.Service.PointageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pointages")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PointageController {

    private final PointageService pointageService;

    // ════ EMPLOYÉ ════

    // Pointer entrée — heure automatique
    @PostMapping("/entree/{userId}")
    public ResponseEntity<?> pointerEntree(@PathVariable Long userId) {
        try {
            Pointage p = pointageService.pointerEntree(userId);
            return ResponseEntity.ok(p);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Pointer sortie — heure automatique
    @PostMapping("/sortie/{userId}")
    public ResponseEntity<?> pointerSortie(@PathVariable Long userId) {
        try {
            Pointage p = pointageService.pointerSortie(userId);
            return ResponseEntity.ok(p);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Historique d'un employé
    @GetMapping("/employe/{userId}")
    public ResponseEntity<List<Pointage>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(pointageService.getPointagesByUser(userId));
    }

    // ════ ADMIN ════

    // Tous les pointages
    @GetMapping
    public ResponseEntity<List<Pointage>> getAll() {
        return ResponseEntity.ok(pointageService.getAllPointages());
    }

    // Pointages du jour
    @GetMapping("/aujourd-hui")
    public ResponseEntity<List<Pointage>> getDuJour() {
        return ResponseEntity.ok(pointageService.getPointagesDuJour());
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        pointageService.deletePointage(id);
        return ResponseEntity.ok().build();
    }
}