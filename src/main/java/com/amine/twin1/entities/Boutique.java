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
public class Boutique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    @Enumerated
    private Category category;

    @ManyToOne
    private CentreCommercial centreCommercial;

    @ManyToMany
    private List<Client> clients;
}
