package com.infotike.rh_backend.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "pointages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pointage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Date du pointage

    private LocalDate date;

    // Heure du pointage

    private LocalTime heure;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypePointage type; // ENTREE ou SORTIE

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserInfo user;





}
