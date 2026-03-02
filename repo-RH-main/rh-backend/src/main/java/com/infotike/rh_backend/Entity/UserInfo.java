package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    private String telephone;
    private String poste;
    private LocalDate dateEmbauche;
    private Boolean active = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleName role;
    // Ajoute ces champs dans UserInfo.java
    private Integer soldeConge = 30; // ← solde annuel par défaut (30 jours)
    private Integer soldeUtilise = 0; // ← jours utilisés

    // ✅ Ce champ est requis par Departement.mappedBy = "departement"
    @ManyToOne
    @JoinColumn(name = "departement_id")
    private Departement departement;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Absence> absences;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Pointage> pointages;

    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Recrutement> recrutements;

    @OneToMany(mappedBy = "candidat")
    @JsonIgnore
    private List<Condidature> condidatures;

    @ManyToMany(mappedBy = "participants")
    @JsonIgnore
    private List<Formation> formations;

    @OneToOne(mappedBy = "user")
    @JsonIgnore
    private Contrat contrat;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Conge> conges;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<EvolutionCarriere> evolutionsCarriere = new ArrayList<>();
}