package com.amine.twin1.services;



import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Boutique;
import com.amine.twin1.entities.CentreCommercial;
import com.amine.twin1.entities.Chambre;
import com.amine.twin1.repositories.BlocRepository;
import com.amine.twin1.repositories.BoutiqueRepository;
import com.amine.twin1.repositories.CentreCommercialRepository;
import com.amine.twin1.repositories.ChambreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CentreServiceImpl implements ICentreService {


    private final CentreCommercialRepository cp;
    private final BoutiqueRepository b;
    @Override
    public void ajoutCentre(CentreCommercial Centre) {
        cp.save(Centre);

    }

    @Override
    public void ajouterEtAffecterlisteBoutiques(List<Boutique> lb, Long idCentre) {
        CentreCommercial centre = cp.findById(idCentre).orElse(null);

        centre.getBoutiques().addAll(lb);
        cp.save(centre);
    }
}
