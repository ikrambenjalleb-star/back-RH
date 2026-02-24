package com.infotike.rh_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "conges")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Conge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeConge type;

    private LocalDate dateDebut;

    private LocalDate dateFin;



    // 🔗 Plusieurs congés pour un employé



    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserInfo user;

    private LocalDate dateDemande;

}
