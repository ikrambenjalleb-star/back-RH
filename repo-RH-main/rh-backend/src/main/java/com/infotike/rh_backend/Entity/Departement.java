package com.infotike.rh_backend.Entity;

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
    private List<UserInfo> users;


    @OneToMany(mappedBy = "departement")
    private List<Recrutement> recrutements;

}