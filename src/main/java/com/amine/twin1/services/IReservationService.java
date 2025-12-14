// IReservationService.java
package com.amine.twin1.services;

import com.amine.twin1.entities.Chambre;
import com.amine.twin1.entities.Reservation;
import com.amine.twin1.entities.TypeChambre;

import java.util.Date;
import java.util.List;

public interface IReservationService {
    Reservation addReservation(Reservation reservation);
    List<Reservation> retriveAllReservations();
    Reservation retriveReservation(String id);
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(String id);
    Reservation ajouterReservation(long idBloc, long cinEtudiant);
    Reservation annulerReservation(long cinEtudiant);


    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
}