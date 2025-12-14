package com.amine.twin1.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class CentreCommercial
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String adresse;
    private String password;


    @OneToMany(mappedBy = "centreCommercial", cascade = CascadeType.ALL )
    private List<Boutique> boutiques;


}
