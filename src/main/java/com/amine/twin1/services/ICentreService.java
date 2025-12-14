package com.amine.twin1.services;
import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Boutique;
import com.amine.twin1.entities.CentreCommercial;

import java.util.List;

public interface ICentreService {
    void ajoutCentre(CentreCommercial Centre);
//    void ajouterEtAffecterClientBoutique(Client )


    void ajouterEtAffecterlisteBoutiques(List<Boutique> lb , Long idCentre);
}
