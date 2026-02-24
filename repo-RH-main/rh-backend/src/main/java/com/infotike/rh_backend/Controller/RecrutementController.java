package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Recrutement;
import com.infotike.rh_backend.Service.RecrutementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recrutements")
@RequiredArgsConstructor
@CrossOrigin
public class RecrutementController {

    private final RecrutementService recrutementService;

    // CREATE
    @PostMapping("/ajouter/{rhId}/{departementId}")
    public ResponseEntity<Recrutement> creer(
            @PathVariable Long rhId,
            @PathVariable Long departementId,
            @RequestBody Recrutement recrutement) {

        return ResponseEntity.ok(
                recrutementService.creerRecrutement(rhId, departementId, recrutement)
        );
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Recrutement>> getAll() {
        return ResponseEntity.ok(recrutementService.getTous());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Recrutement> getById(@PathVariable Long id) {
        return recrutementService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PatchMapping("/{id}")
    public ResponseEntity<Recrutement> update(
            @PathVariable Long id,
            @RequestBody Recrutement recrutement) {

        return ResponseEntity.ok(
                recrutementService.update(id, recrutement)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        recrutementService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // CHANGER STATUT
    @PutMapping("/{id}/statut/{statut}")
    public ResponseEntity<Recrutement> changerStatut(
            @PathVariable Long id,
            @PathVariable String statut) {

        return ResponseEntity.ok(
                recrutementService.changerStatut(id, statut)
        );
    }
}