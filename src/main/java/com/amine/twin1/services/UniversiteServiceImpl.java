package com.amine.twin1.services;

import com.amine.twin1.entities.Foyer;
import com.amine.twin1.entities.Universite;
import com.amine.twin1.repositories.FoyerRepository;
import com.amine.twin1.repositories.UniversiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversiteServiceImpl implements IUniversiteService {

    private final UniversiteRepository universiteRepository;
    private final FoyerRepository foyerRepository;

    @Override
    public List<Universite> retrieveAllUniversities() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite addUniversite(Universite u) {
        return universiteRepository.save(u);
    }

    @Override
    public Universite updateUniversite(Universite u) {
        return universiteRepository.save(u);
    }

    @Override
    public Universite retrieveUniversite(long idUniversite) {
        return universiteRepository.findById(idUniversite).orElse(null);
    }

    @Override
    public void removeUniversite(long idUniversite) {
        universiteRepository.deleteById(idUniversite);
    }

    @Override
    public Universite affecterFoyerToUniversite(Universite universite) {
        if (universite.getFoyer() != null) {
            Foyer foyer = universite.getFoyer();
            foyer.setUniversite(universite);
        }
        return universiteRepository.save(universite);
    }
    @Override
    public Universite affecterFoyerToUniversite(long universiteId, long foyerId) {
        Universite universite = universiteRepository.findById(universiteId).orElse(null);
        Foyer foyer = foyerRepository.findById(foyerId).orElse(null);

        if (universite != null && foyer != null) {
            foyer.setUniversite(universite);
            foyerRepository.save(foyer);
        }

        return universite;
    }
    @Override
    public Universite desaffecterFoyerAUniversite(long idUniversite) {

        Universite universite = universiteRepository.findById(idUniversite)
                .orElse(null);

        if (universite == null) {
            return null;
        }

        Foyer foyer = universite.getFoyer();
        if (foyer != null) {
            foyer.setUniversite(null);
            universite.setFoyer(null);

            foyerRepository.save(foyer);
            universiteRepository.save(universite);
        }

        return universite;
    }


}
