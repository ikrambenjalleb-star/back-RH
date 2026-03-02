package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "recrutements")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "rh_id", nullable = false)
    @JsonIgnoreProperties({"recrutements", "absences", "conges", "contrat",
            "pointages", "condidatures", "formations",
            "evolutionsCarriere", "password"})
    private UserInfo user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "departement_id", nullable = false)
    @JsonIgnoreProperties({"users", "recrutements"})
    private Departement departement;

    @OneToMany(mappedBy = "recrutement")
    @JsonIgnore
    private List<Condidature> condidatures;
}