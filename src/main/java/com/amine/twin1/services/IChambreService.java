// IChambreService.java
package com.amine.twin1.services;

import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Chambre;
import com.amine.twin1.entities.TypeChambre;
import java.util.List;

public interface IChambreService {
    Chambre addChambre(Chambre chambre);
    List<Chambre> retriveAllChambres();
    Chambre retriveChambre(Long id);
    Chambre updateChambre(Chambre chambre);
    void deleteChambre(Long id);
    List<Chambre> getChambresParNomUniversite(String nomUniversite);

    List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC);

    List<Chambre> getChambresParBlocEtTypeQ(long idBloc, TypeChambre typeC);

    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type);
}