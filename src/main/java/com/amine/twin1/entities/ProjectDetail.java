

package com.amine.twin1.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
public class ProjectDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <-- auto-increment
    private Long id;
    private String projectId;
    private String technologie;
    private String dateDebut;
}
