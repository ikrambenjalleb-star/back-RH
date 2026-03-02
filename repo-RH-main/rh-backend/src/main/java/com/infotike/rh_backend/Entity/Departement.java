package com.infotike.rh_backend.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "departements")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String description;

    @OneToMany(mappedBy = "departement")
    @JsonIgnore
    private List<UserInfo> users;

    @OneToMany(mappedBy = "departement")
    @JsonIgnore // ← ajouté pour éviter boucle JSON
    private List<Recrutement> recrutements;
}