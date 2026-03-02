package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "conges")
@Data @AllArgsConstructor @NoArgsConstructor
public class Conge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeConge type;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private LocalDate dateDemande;
    private Integer   nombreJours;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutConge statut = StatutConge.EN_ATTENTE;

    private String commentaireAdmin;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"conges","absences","contrat","pointages",
            "recrutements","condidatures","formations",
            "evolutionsCarriere","password"})
    private UserInfo user;

    @PrePersist
    public void beforeCreate() {
        if (dateDemande == null) dateDemande = LocalDate.now();
        if (statut == null)      statut = StatutConge.EN_ATTENTE;
        calculerJours();
    }

    @PreUpdate
    public void beforeUpdate() { calculerJours(); }

    private void calculerJours() {
        if (dateDebut != null && dateFin != null)
            this.nombreJours = (int) ChronoUnit.DAYS.between(dateDebut, dateFin) + 1;
    }
}