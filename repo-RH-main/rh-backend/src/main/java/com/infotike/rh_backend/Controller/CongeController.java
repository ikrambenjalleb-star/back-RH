package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Conge;
import com.infotike.rh_backend.Service.CongeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conges")
@RequiredArgsConstructor
@CrossOrigin
public class CongeController {

    private final CongeService congeService;

    // CREATE
    @PostMapping("/add/{userId}")
    public ResponseEntity<Conge> createConge(
            @PathVariable Long userId,
            @RequestBody Conge conge) {

        return ResponseEntity.ok(congeService.createConge(conge, userId));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Conge>> getAllConges() {
        return ResponseEntity.ok(congeService.getAllConges());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Conge> getCongeById(@PathVariable Long id) {
        return congeService.getCongeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE (partiel)
    @PatchMapping("/{id}")
    public ResponseEntity<Conge> updateConge(
            @PathVariable Long id,
            @RequestBody Conge updatedConge) {

        return ResponseEntity.ok(congeService.updateConge(id, updatedConge));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConge(@PathVariable Long id) {
        congeService.deleteConge(id);
        return ResponseEntity.noContent().build();
    }

    // READ BY USER
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Conge>> getCongesByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(congeService.getCongesByUser(userId));
    }
}