package com.infotike.rh_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "candidatures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Condidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateCandidature;



    private String cvPath;
    private String lettreMotivationPath;


    @Enumerated(EnumType.STRING)
    private StatutCandidature statut;

    // 🔗 Candidat (User avec ROLE_CANDIDATEUR)
    @ManyToOne
    @JoinColumn(name = "candidat_id", nullable = false)
    private UserInfo candidat;

    // 🔗 Offre concernée
    @ManyToOne
    @JoinColumn(name = "recrutement_id", nullable = false)
    private Recrutement recrutement;




}