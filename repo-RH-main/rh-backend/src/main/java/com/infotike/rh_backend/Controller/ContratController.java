package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Contrat;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Service.ContratService;
import com.infotike.rh_backend.Service.UserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@CrossOrigin
public class ContratController {

    private final ContratService contratService;
    private final UserInfoService userInfoService;

    // CREATE
    @PostMapping("/ajouter/{userId}")
    public ResponseEntity<Contrat> creerContrat(
            @PathVariable Long userId,
            @RequestBody Contrat contrat) {

        return ResponseEntity.ok(
                contratService.creerContrat(userId, contrat)
        );
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Contrat>> getTous() {
        return ResponseEntity.ok(
                contratService.getTousLesContrats()
        );
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Contrat> getById(@PathVariable Long id) {
        return contratService.getContratById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // READ BY EMPLOYE
    @GetMapping("/employe/{userId}")
    public ResponseEntity<List<Contrat>> getContratsUser(
            @PathVariable Long userId) {

        UserInfo user = userInfoService.getUser(userId);

        return ResponseEntity.ok(
                contratService.getContratsParUser(user)
        );
    }

    // UPDATE
    @PatchMapping("/{id}")
    public ResponseEntity<Contrat> update(
            @PathVariable Long id,
            @RequestBody Contrat contrat) {

        return ResponseEntity.ok(
                contratService.updateContrat(id, contrat)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contratService.deleteContrat(id);
        return ResponseEntity.noContent().build();
    }
}