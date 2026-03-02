package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "absences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Absence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeAbsence type;

    private Integer nombreJours;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"absences", "conges", "contrats", "pointages",
            "recrutements", "condidatures", "formations",
            "evolutionsCarriere", "password"})
    private UserInfo user;  // ← @JsonIgnore retiré, remplacé par @JsonIgnoreProperties

    @PrePersist
    @PreUpdate
    public void calculerNombreJours() {
        if (dateDebut != null && dateFin != null) {
            this.nombreJours = (int) ChronoUnit.DAYS.between(dateDebut, dateFin) + 1;
        }
    }
}