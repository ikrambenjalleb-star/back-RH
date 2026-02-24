package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "evolution_carriere")
public class EvolutionCarriere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dateChangement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleName ancienRole;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleName nouveauRole;

    private String motif;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private UserInfo user;
}