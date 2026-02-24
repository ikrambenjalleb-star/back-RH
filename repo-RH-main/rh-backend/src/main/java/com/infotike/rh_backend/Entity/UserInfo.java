package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Absence> absences;


    @ManyToOne
    @JoinColumn(name = "departement_id")
    private Departement departement;


    @OneToMany(mappedBy = "user")
    private List<Pointage> pointages;


    @OneToMany(mappedBy = "user")
    private List<Recrutement> recrutements;

    @OneToMany(mappedBy = "candidat")
    private List<Condidature> condidatures;

    @ManyToMany(mappedBy = "participants")
    private List<Formation> formations;

    @OneToOne(mappedBy = "user")
    private Contrat contrat;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Conge> conges;


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<EvolutionCarriere> evolutionsCarriere = new ArrayList<>();



}