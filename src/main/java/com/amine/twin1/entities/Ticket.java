package com.amine.twin1.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long numT;
    @Enumerated(EnumType.STRING)
    private Category category;
    private boolean status;
    private Float price;
    @ManyToOne
    @JoinColumn(name = "SportEvent_id")
    private SportEvent sportEvent;
}
