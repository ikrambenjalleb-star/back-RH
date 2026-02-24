package com.infotike.rh_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "contrats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeContrat typeContrat;

    private LocalDate dateDebut;

    private LocalDate dateFin; // null si CDI

    private Double salaire;

    @Column(length = 2000)
    private String conditions;

    private LocalDate dateCreation;


    @OneToOne
    @JoinColumn(name = "user_id")
    private UserInfo user;


}
