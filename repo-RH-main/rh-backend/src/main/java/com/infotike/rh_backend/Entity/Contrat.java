package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "contrats")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeContrat typeContrat;

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Double salaire;

    @Column(length = 2000)
    private String conditions;

    private LocalDate dateCreation;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"contrat", "absences", "conges", "pointages",
            "recrutements", "condidatures", "formations",
            "evolutionsCarriere", "password"})
    private UserInfo user;

    @PrePersist
    public void prePersist() {
        if (dateCreation == null) dateCreation = LocalDate.now();
    }
}