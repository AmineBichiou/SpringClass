// ReservationServiceImpl.java
package com.amine.twin1.services;

import com.amine.twin1.entities.*;
import com.amine.twin1.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final EtudiantRepository etudiantRepository;
    private final ChambreRepository chambreRepository;
    private final UniversiteRepository universiteRepository;
    private final BlocRepository blocRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> retriveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retriveReservation(String id) {
        return reservationRepository.findById(id).orElse(null);
    }


    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(String id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public Reservation ajouterReservation(long idBloc, long cinEtudiant) {
        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        if (bloc == null) return null;
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);
        if (etudiant == null) return null;

        List<Chambre> chambres = chambreRepository.findByBloc(bloc);
        Chambre chambreDisponible = null;
        for (Chambre chambre : chambres) {
            int maxCapacite = switch (chambre.getTypeChambre()) {
                case SIMPLE -> 1;
                case DOUBLE -> 2;
                case TRIPLE -> 3;
            };

            int nbReservations = reservationRepository.countByChambre(chambre);

            if (nbReservations < maxCapacite) {
                chambreDisponible = chambre;
                break;
            }
        }
        if (chambreDisponible == null) {
            return null;
        }
        Reservation reservation = new Reservation();
        reservation.setEstValide(true);
        reservation.setEtudiants(List.of(etudiant)); // wrap in list
        reservation.setChambre(chambreDisponible);
        String numReservation = chambreDisponible.getNumeroChambre()
                + "-" + chambreDisponible.getBloc().getNomBloc()
                + "-" + (LocalDate.now().getYear());

        reservation.setIdReservation(numReservation);
        reservation.setAnneeUniversitaire(java.sql.Date.valueOf(LocalDate.now()));

        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation annulerReservation(long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);
        if (etudiant == null) return null;

        Reservation reservation = reservationRepository.findByEtudiants(etudiant);
        if (reservation == null) return null;
        reservation.setEstValide(false);

        reservation.getEtudiants().remove(etudiant);
        Chambre chambre = reservation.getChambre();
        if (chambre != null) {
            reservation.setChambre(null);
            chambreRepository.save(chambre);
        }
        return reservationRepository.save(reservation);
    }

    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        Universite universite = universiteRepository.findByNomUniversite(nomUniversite);
        if (universite == null) {
            return Collections.emptyList();
        }
        return reservationRepository.findByAnneeUniversitaireAndUniversite(anneeUniversite, universite.getIdUniversite());
    }
}



