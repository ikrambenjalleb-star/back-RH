package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Entity.Absence;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Service.AbsenceService;
import com.infotike.rh_backend.Service.UserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/absences")
@RequiredArgsConstructor
@CrossOrigin
public class AbsenceController {

    private final AbsenceService absenceService;
    private final UserInfoService userInfoService;

    // ==============================
    // ✅ CREATE
    // ==============================
    @PostMapping("/add/{userId}")
    public ResponseEntity<Absence> ajouterAbsence(
            @PathVariable Long userId,
            @RequestBody Absence absence) {

        UserInfo user = userInfoService.getUser(userId);
        absence.setUser(user);

        return ResponseEntity.ok(absenceService.ajouterAbsence(absence));
    }

    // ==============================
    // ✅ GET ALL
    // ==============================
    @GetMapping
    public ResponseEntity<List<Absence>> getAllAbsences() {
        return ResponseEntity.ok(absenceService.getAllAbsences());
    }

    // ==============================
    // ✅ GET BY ID
    // ==============================
    @GetMapping("/{id}")
    public ResponseEntity<Absence> getAbsenceById(@PathVariable Long id) {
        return absenceService.getAbsenceById(id)
                .map(ResponseEntity::ok)       // Si présent, renvoie 200 OK avec l'objet
                .orElse(ResponseEntity.notFound().build());  // Sinon 404 Not Found
    }
    // ==============================
    // ✅ GET BY USER
    // ==============================
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Absence>> getAbsencesUser(@PathVariable Long userId) {
        UserInfo user = userInfoService.getUser(userId);
        return ResponseEntity.ok(absenceService.getAbsencesParUser(user));
    }

    // ==============================
    // ✅ UPDATE
    // ==============================
    @PutMapping("/{id}")
    public ResponseEntity<Absence> updateAbsence(
            @PathVariable Long id,
            @RequestBody Absence absence) {

        return ResponseEntity.ok(absenceService.updateAbsence(id, absence));
    }

    // ==============================
    // ✅ DELETE
    // ==============================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAbsence(@PathVariable Long id) {
        try {
            absenceService.deleteAbsence(id);
            return ResponseEntity.ok("Absence deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Absence non trouvée: " + id);
        }
    }
}