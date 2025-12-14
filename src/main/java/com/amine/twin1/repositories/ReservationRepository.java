// ReservationRepository.java
package com.amine.twin1.repositories;

import com.amine.twin1.entities.Chambre;
import com.amine.twin1.entities.Etudiant;
import com.amine.twin1.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    List<Reservation> findByEstValide(boolean estValide);
    List<Reservation> findByAnneeUniversitaire(Date anneeUniversitaire);
    List<Reservation> findByChambreIdChambre(Long idChambre);
    Reservation findByEtudiants(Etudiant etudiant);
    @Query("SELECT r FROM Reservation r " +
            "WHERE r.anneeUniversitaire = :anneeUniversitaire " +
            "AND r.chambre.bloc.foyer.universite.idUniversite = :idUniversite")
    List<Reservation> findByAnneeUniversitaireAndUniversite(
            @Param("anneeUniversitaire") Date anneeUniversitaire,
            @Param("idUniversite") Long idUniversite
    );

    int countByChambre(Chambre chambre);
}