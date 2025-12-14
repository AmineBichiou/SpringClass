package com.amine.twin1.services;

import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Chambre;
import com.amine.twin1.entities.TypeChambre;
import com.amine.twin1.entities.Universite;
import com.amine.twin1.repositories.BlocRepository;
import com.amine.twin1.repositories.ChambreRepository;
import com.amine.twin1.repositories.UniversiteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChambreServiceImpl implements IChambreService {

    private final ChambreRepository chambreRepository;
    private final UniversiteRepository universiteRepository;
    private final BlocRepository blocRepository;


    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> retriveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retriveChambre(Long id) {
        return chambreRepository.findById(id).orElse(null);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long id) {
        chambreRepository.deleteById(id);
    }

    @Override
    public List<Chambre> getChambresParNomUniversite(String nomUniversite) {

        List<Chambre> result = new ArrayList<>();
        List<Universite> universites = universiteRepository.findAll();

        Universite universiteTrouvee = null;
        for (Universite u : universites) {
            if (u.getNomUniversite() != null && u.getNomUniversite().equals(nomUniversite)) {
                universiteTrouvee = u;
                break;
            }
        }

        if (universiteTrouvee == null || universiteTrouvee.getFoyer() == null) {
            return result;
        }
        List<Bloc> blocs = universiteTrouvee.getFoyer().getBlocs();
        if (blocs != null) {
            for (Bloc bloc : blocs) {
                if (bloc.getChambres() != null) {
                    for (Chambre chambre : bloc.getChambres()) {
                        result.add(chambre);
                    }
                }
            }
        }

        return result;
    }

    @Override
    public List<Chambre> getChambresParBlocEtType(long idBloc, TypeChambre typeC) {
        return chambreRepository.findByBlocIdBlocAndTypeChambre(idBloc, typeC);
    }
    @Override
    public List<Chambre> getChambresParBlocEtTypeQ(long idBloc, TypeChambre typeC) {
        return chambreRepository.findChambresByBlocAndType(idBloc, typeC);
    }

    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            String nomUniversite,
            TypeChambre type
    ) {
        return chambreRepository.findChambresNonReserveesByUniversiteEtType(nomUniversite, type);
    }

//    @Scheduled(cron = "0 * * * * *") // every minute
//    public void listeChambresParBloc() {
//        List<Bloc> blocs = blocRepository.findAll();
//
//        for (Bloc bloc : blocs) {
//            log.info("Bloc => " + bloc.getNomBloc() + " ayant une capacité " + bloc.getCapaciteBloc());
//            if (bloc.getChambres() == null || bloc.getChambres().isEmpty()) {
//                log.info("Pas de chambre disponible dans ce bloc");
//            } else {
//                log.info("La liste des chambres pour ce bloc:");
//                for (Chambre c : bloc.getChambres()) {
//                    log.info("NumChambre: " + c.getNumeroChambre() + " type: " + c.getTypeChambre());
//                }
//            }
//            log.info("***********************");
//        }
//    }
//    @Scheduled(cron = "0 */5 * * * *") // every 5 minutes
//    public void pourcentageChambreParTypeChambre() {
//        List<Chambre> allChambres = chambreRepository.findAll();
//        int total = allChambres.size();
//        if (total == 0) return;
//
//        int simple = 0, doublec = 0, triple = 0;
//        for (Chambre c : allChambres) {
//            if (c.getTypeChambre() == TypeChambre.SIMPLE) simple++;
//            else if (c.getTypeChambre() == TypeChambre.DOUBLE) doublec++;
//            else if (c.getTypeChambre() == TypeChambre.TRIPLE) triple++;
//        }
//
//        log.info("Total: " + total);
//        log.info("Simple: " + (simple * 100 / total) + "%");
//        log.info("Double: " + (doublec * 100 / total) + "%");
//        log.info("Triple: " + (triple * 100 / total) + "%");
//    }
//
//    @Scheduled(cron = "0 */5 * * * *") // every 5 minutes
//    public void nbPlacesDisponibleParChambreAnneeEnCours() {
//        List<Chambre> allChambres = chambreRepository.findAll();
//        for (Chambre c : allChambres) {
//            int placesRes = 0;
//            if (c.getReservations() != null) {
//                placesRes = c.getReservations().size();
//            }
//            long capacite = 1;
//            long placesDispo = capacite - placesRes;
//            if (placesDispo <= 0) {
//                log.info("La chambre " + c.getTypeChambre() + " " + c.getNumeroChambre() + " est complete");
//            } else {
//                log.info("Le nombre de place disponible pour la chambre " + c.getTypeChambre() + " " + c.getNumeroChambre() + " est " + placesDispo);
//            }
//        }
//    }
}

