package com.infotike.rh_backend.Entity;
import com.infotike.rh_backend.Entity.TypeAbsence;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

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

    // 📅 Date début absence

    private LocalDate dateDebut;

    // 📅 Date fin absence

    private LocalDate dateFin;

    // 📌 Type d'absence (CONGE, MALADIE, SANS_SOLDE...)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeAbsence type;


    // 🔢 Nombre de jours (optionnel mais professionnel)
    private Integer nombreJours;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserInfo user;




}