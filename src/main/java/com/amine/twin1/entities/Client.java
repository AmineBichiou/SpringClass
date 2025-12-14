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
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private Genre genre;

    @ManyToMany(mappedBy = "clients", cascade = CascadeType.ALL )
    private List<Boutique> boutiques;
}
