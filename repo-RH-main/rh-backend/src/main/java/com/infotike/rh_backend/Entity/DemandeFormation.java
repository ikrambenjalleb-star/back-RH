package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "demandes_formation")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class DemandeFormation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateDemande;
    private String    motif;
    private String    commentaireAdmin;

    @Enumerated(EnumType.STRING)
    private StatutDemande statut = StatutDemande.EN_ATTENTE;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties({"formations","absences","conges","contrat",
            "pointages","recrutements","condidatures",
            "evolutionsCarriere","password"})
    private UserInfo user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "formation_id")
    @JsonIgnoreProperties({"participants","demandesFormation"})
    private Formation formation;

    @PrePersist
    public void prePersist() {
        if (dateDemande == null) dateDemande = LocalDate.now();
        if (statut == null)      statut = StatutDemande.EN_ATTENTE;
    }
}