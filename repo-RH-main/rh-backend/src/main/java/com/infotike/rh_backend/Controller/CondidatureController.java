package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Condidature;
import com.infotike.rh_backend.Service.CondidatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/candidatures")
@RequiredArgsConstructor
@CrossOrigin
public class CondidatureController {

    private final CondidatureService candidatureService;

    // POSTULER
    @PostMapping("/postuler/{candidatId}/{recrutementId}")
    public ResponseEntity<Condidature> postuler(
            @PathVariable Long candidatId,
            @PathVariable Long recrutementId,
            @RequestParam("cv") MultipartFile cv,
            @RequestParam("lettre") MultipartFile lettreMotivation
    ) {

        return ResponseEntity.ok(
                candidatureService.postuler(
                        candidatId,
                        recrutementId,
                        cv,
                        lettreMotivation
                )
        );
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Condidature>> getAll() {
        return ResponseEntity.ok(candidatureService.getToutes());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Condidature> getById(@PathVariable Long id) {
        return candidatureService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CANDIDATURES D’UN CANDIDAT
    @GetMapping("/candidat/{candidatId}")
    public ResponseEntity<List<Condidature>> getParCandidat(
            @PathVariable Long candidatId) {

        return ResponseEntity.ok(
                candidatureService.getParCandidat(candidatId)
        );
    }

    // CANDIDATURES D’UNE OFFRE
    @GetMapping("/recrutement/{recrutementId}")
    public ResponseEntity<List<Condidature>> getParRecrutement(
            @PathVariable Long recrutementId) {

        return ResponseEntity.ok(
                candidatureService.getParRecrutement(recrutementId)
        );
    }

    // CHANGER STATUT (RH)
    @PutMapping("/{id}/statut/{statut}")
    public ResponseEntity<Condidature> changerStatut(
            @PathVariable Long id,
            @PathVariable String statut) {

        return ResponseEntity.ok(
                candidatureService.changerStatut(id, statut)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        candidatureService.delete(id);
        return ResponseEntity.noContent().build();
    }
}