package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.DemandeFormation;
import com.infotike.rh_backend.Service.DemandeFormationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/demandes-formation")
@RequiredArgsConstructor
@CrossOrigin("*")
public class DemandeFormationController {

    private final DemandeFormationService service;

    // ── EMPLOYÉ ──

    // Soumettre une demande
    @PostMapping("/soumettre/{userId}/{formationId}")
    public ResponseEntity<?> soumettre(
            @PathVariable Long userId,
            @PathVariable Long formationId,
            @RequestBody(required = false) Map<String, String> body) {
        try {
            String motif = body != null ? body.getOrDefault("motif", "") : "";
            return ResponseEntity.ok(service.soumettreDemande(userId, formationId, motif));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Mes demandes
    @GetMapping("/employe/{userId}")
    public ResponseEntity<List<DemandeFormation>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getDemandesByUser(userId));
    }

    // ── ADMIN ──

    // Toutes les demandes
    @GetMapping
    public ResponseEntity<List<DemandeFormation>> getAll() {
        return ResponseEntity.ok(service.getAllDemandes());
    }

    // Seulement EN_ATTENTE
    @GetMapping("/en-attente")
    public ResponseEntity<List<DemandeFormation>> getEnAttente() {
        return ResponseEntity.ok(service.getDemandesEnAttente());
    }

    // Approuver ou refuser
    @PutMapping("/{id}/statut")
    public ResponseEntity<?> changerStatut(
            @PathVariable Long id,
            @RequestParam String statut,
            @RequestParam(required = false) String commentaire) {
        try {
            return ResponseEntity.ok(service.changerStatut(id, statut, commentaire));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteDemande(id);
        return ResponseEntity.ok().build();
    }
}