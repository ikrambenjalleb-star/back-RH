package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Pointage;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Service.PointageService;
import com.infotike.rh_backend.Service.UserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/pointages")
@RequiredArgsConstructor
@CrossOrigin
public class PointageController {

    private final PointageService pointageService;
    private final UserInfoService userInfoService;

    // CREATE
    @PostMapping("/ajouter/{userId}")
    public ResponseEntity<Pointage> creer(
            @PathVariable Long userId,
            @RequestBody Pointage pointage) {

        return ResponseEntity.ok(
                pointageService.creerPointage(userId, pointage)
        );
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Pointage>> getAll() {
        return ResponseEntity.ok(
                pointageService.getTousLesPointages()
        );
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Pointage> getById(@PathVariable Long id) {
        return pointageService.getPointageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // READ BY EMPLOYE
    @GetMapping("/employe/{userId}")
    public ResponseEntity<List<Pointage>> getByUser(
            @PathVariable Long userId) {

        UserInfo user = userInfoService.getUser(userId);

        return ResponseEntity.ok(
                pointageService.getPointagesParUser(user)
        );
    }

    // READ BY EMPLOYE + DATE
    @GetMapping("/employe/{userId}/{date}")
    public ResponseEntity<List<Pointage>> getByUserEtDate(
            @PathVariable Long userId,
            @PathVariable String date) {

        UserInfo user = userInfoService.getUser(userId);

        return ResponseEntity.ok(
                pointageService.getPointagesParUserEtDate(
                        user,
                        LocalDate.parse(date)
                )
        );
    }

    // UPDATE
    @PatchMapping("/{id}")
    public ResponseEntity<Pointage> update(
            @PathVariable Long id,
            @RequestBody Pointage pointage) {

        return ResponseEntity.ok(
                pointageService.updatePointage(id, pointage)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pointageService.deletePointage(id);
        return ResponseEntity.noContent().build();
    }
}