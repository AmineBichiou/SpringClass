// ReservationController.java
package com.amine.twin1.controllers;

import com.amine.twin1.entities.Reservation;
import com.amine.twin1.services.IReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@Tag(name = "Reservation")
@RestController
@RequestMapping("/reservation")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReservationController {
    private final IReservationService reservationService;

    @Operation(summary = "Add a new reservation")
    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }
    @Operation(summary = "Get all reservations")

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.retriveAllReservations();
    }

    @Operation(summary = "Get a reservation by ID")
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable String id) {
        return reservationService.retriveReservation(id);
    }
    @Operation(summary = "Update an existing reservation")
    @PutMapping("/{id}")
    public Reservation updateReservation(@PathVariable String id, @RequestBody Reservation reservation) {
        reservation.setIdReservation(id);
        return reservationService.updateReservation(reservation);
    }
    @Operation(summary = "Delete a reservation by ID")

    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable String id) {
        reservationService.deleteReservation(id);
    }

    @Operation(summary = "Annuler la réservation d'un étudiant selon son CIN")
    @PutMapping("/annuler/{cinEtudiant}")
    public Reservation annulerReservation(@PathVariable long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }
    @Operation(summary = "Ajouter une réservation pour un étudiant dans un bloc")
    @PostMapping("/ajouter/{idBloc}/{cinEtudiant}")
    public Reservation ajouterReservation(
            @PathVariable long idBloc,
            @PathVariable long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }


    @Operation(summary = "Obtenir les réservations par année universitaire et par université")
    @GetMapping("/par-annee-et-universite/{annee}/{nomUniversite}")
    public List<Reservation> getReservationsParAnneeEtUniversite(
            @PathVariable("annee") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversitaire,
            @PathVariable("nomUniversite") String nomUniversite
    ) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(
                anneeUniversitaire,
                nomUniversite
        );
    }


}