package com.infotike.rh_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "formations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nom de la formation
    @Column(nullable = false)
    private String titre;

    @Column(length = 2000)
    private String description;

    // Type : INTERNE / EXTERNE / EN_LIGNE
    @Enumerated(EnumType.STRING)
    private TypeFormation type;

    @Column(nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private LocalDate dateFin;

    // Organisme formateur
    private String organisme;

    // Coût total
    private Double cout;

    // Lieu de formation
    private String lieu;

    // Nombre maximum de participants
    private Integer capaciteMax;


    // Date de création
    private LocalDate dateCreation;




    @ManyToMany
    @JoinTable(
            name = "formation_participants",
            joinColumns = @JoinColumn(name = "formation_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<UserInfo> participants;




}
