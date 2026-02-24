
package com.infotike.rh_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
    @Table(name = "recrutements")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public class Recrutement {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;


        private String poste;

        @Column(length = 2000)
        private String description;

        private Integer experienceMin;

        @Enumerated(EnumType.STRING)
        private TypeContrat typeContrat;

        private LocalDate datePublication;

        @Enumerated(EnumType.STRING)
        private StatutRecrutement statut;

        // 🔗 RH qui publie l’offre
        @ManyToOne
        @JoinColumn(name = "rh_id", nullable = false)
        private UserInfo user;

        // 🔗 Département
        @ManyToOne
        @JoinColumn(name = "departement_id", nullable = false)
        private Departement departement;


        @OneToMany(mappedBy = "recrutement")
        private List<Condidature> condidatures;

    }