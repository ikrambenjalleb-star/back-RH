package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Conge;
import com.infotike.rh_backend.Service.CongeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/conges")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CongeController {

    private final CongeService congeService;

    // ════ EMPLOYÉ ════

    // Soumettre une demande
    @PostMapping("/demande/{userId}")
    public ResponseEntity<Conge> soumettreDemandeConge(
            @PathVariable Long userId,
            @RequestBody Conge conge) {
        return ResponseEntity.ok(congeService.soumettreDemandeConge(userId, conge));
    }

    // Mes demandes
    @GetMapping("/employe/{userId}")
    public ResponseEntity<List<Conge>> getMesConges(@PathVariable Long userId) {
        return ResponseEntity.ok(congeService.getCongesByUserId(userId));
    }

    // ════ ADMIN ════

    // Toutes les demandes
    @GetMapping
    public ResponseEntity<List<Conge>> getAllConges() {
        return ResponseEntity.ok(congeService.getAllConges());
    }

    // Seulement EN_ATTENTE
    @GetMapping("/en-attente")
    public ResponseEntity<List<Conge>> getEnAttente() {
        return ResponseEntity.ok(congeService.getDemandesEnAttente());
    }

    // Approuver ou refuser
    @PutMapping("/{id}/statut")
    public ResponseEntity<Conge> changerStatut(
            @PathVariable Long id,
            @RequestParam String statut,
            @RequestParam(required = false) String commentaire) {
        return ResponseEntity.ok(congeService.changerStatut(id, statut, commentaire));
    }

    // Modifier solde manuellement
    @PutMapping("/solde/{userId}")
    public ResponseEntity<?> modifierSolde(
            @PathVariable Long userId,
            @RequestBody Map<String, Integer> body) {
        congeService.modifierSolde(userId, body.get("solde"));
        return ResponseEntity.ok(Map.of("message", "Solde mis à jour"));
    }

    // Simuler +2j manuellement (test)
    @PostMapping("/simuler-mois")
    public ResponseEntity<?> simulerMois() {
        congeService.crediterTousLesEmployes();
        return ResponseEntity.ok(Map.of("message", "+2 jours ajoutés à tous les employés actifs"));
    }

    // Supprimer
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteConge(@PathVariable Long id) {
        congeService.deleteConge(id);
        return ResponseEntity.ok().build();
    }
    // Initialiser tous les soldes automatiquement
    @PostMapping("/initialiser-soldes")
    public ResponseEntity<?> initialiserTousLesSoldes() {
        congeService.initialiserTousLesSoldes();
        return ResponseEntity.ok(Map.of("message", "Soldes initialisés automatiquement"));
    }

    // Initialiser le solde d'un seul employé
    @PostMapping("/initialiser-solde/{userId}")
    public ResponseEntity<?> initialiserSolde(@PathVariable Long userId) {
        congeService.initialiserSoldeDepuisEmbauche(userId);
        return ResponseEntity.ok(Map.of("message", "Solde initialisé pour l'employé " + userId));
    }
}