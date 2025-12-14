package com.amine.twin1.repositories;

import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Chambre;
import com.amine.twin1.entities.TypeChambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByBlocIdBlocAndTypeChambre(long idBloc, TypeChambre typeChambre);

    @Query("SELECT c FROM Chambre c WHERE c.bloc.idBloc = :blocId AND c.typeChambre = :typeC")
    List<Chambre> findChambresByBlocAndType(@Param("blocId") long blocId, @Param("typeC") TypeChambre typeC);

    @Query("""
           SELECT c FROM Chambre c
           WHERE c.typeChambre = :type
             AND c.bloc.foyer.universite.nomUniversite = :nomUniversite
             AND c.reservations IS EMPTY
           """)
    List<Chambre> findChambresNonReserveesByUniversiteEtType(
            @Param("nomUniversite") String nomUniversite,
            @Param("type") TypeChambre type
    );

    List<Chambre> findByBloc(Bloc bloc);

    Chambre findByNumeroChambre(Long numeroChambre);

//    @Modifying
//    @Query() //where there is a modif
}
