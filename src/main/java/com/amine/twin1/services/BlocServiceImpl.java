package com.amine.twin1.services;

import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Chambre;
import com.amine.twin1.repositories.BlocRepository;
import com.amine.twin1.repositories.ChambreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlocServiceImpl implements IBlocService {

    private final BlocRepository blocRepository;
    private final ChambreRepository chambreRepository;

    @Override
    public List<Bloc> retrieveBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc retrieveBloc(long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public void removeBloc(long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    @Override
    public Bloc affecterChambresABloc(List<Long> numChambre, long idBloc) {

        Bloc bloc = blocRepository.findById(idBloc).orElse(null);
        if (bloc == null) {
            return null;
        }

        for (Long num : numChambre) {
            Chambre chambre = chambreRepository.findByNumeroChambre(num);
            if (chambre != null) {
                chambre.setBloc(bloc);
                chambreRepository.save(chambre);
            }
        }

        return bloc;
    }
}
