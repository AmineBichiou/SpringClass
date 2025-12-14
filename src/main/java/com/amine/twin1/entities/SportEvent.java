package com.amine.twin1.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class SportEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvent;
    @Enumerated(EnumType.STRING)
    private SportType type;
    private LocalDate startDate;
    @OneToMany(mappedBy = "sportEvent", cascade = CascadeType.ALL)
    private List<Ticket> tickets;


}
