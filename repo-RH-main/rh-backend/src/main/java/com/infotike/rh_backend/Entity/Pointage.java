package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "pointages")
@Data @AllArgsConstructor @NoArgsConstructor
public class Pointage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private LocalTime heureEntree;   // ← heure réelle du clic "Entrée"
    private LocalTime heureSortie;   // ← heure réelle du clic "Sortie"

    private Integer dureeMinutes;    // ← calculé auto (sortie - entrée)
    private Boolean retard = false;  // ← true si entrée > 08:00
    private Integer minutesRetard;   // ← combien de minutes de retard

    @Enumerated(EnumType.STRING)
    private StatutPointage statut = StatutPointage.EN_COURS; // EN_COURS, TERMINE, ABSENT

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"pointages","conges","absences","contrat",
            "recrutements","condidatures","formations",
            "evolutionsCarriere","password"})
    private UserInfo user;
}