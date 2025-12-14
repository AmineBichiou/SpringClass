package com.amine.twin1.controllers;

import com.amine.twin1.entities.Chambre;
import com.amine.twin1.entities.TypeChambre;
import com.amine.twin1.services.IChambreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.SortComparator;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Chambre")
@RestController
@RequiredArgsConstructor
@RequestMapping("/chambre")
@Slf4j
public class ChambreController {

    private final IChambreService chambreService;

    @Operation(summary = "Add a new chambre")

    @PostMapping
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @Operation(summary = "Get a chambre by ID")

    @GetMapping("/{id}")
    public Chambre getChambreById(@PathVariable Long id) {
        return chambreService.retriveChambre(id);
    }

    @Operation(summary = "Update an existing chambre")

    @PutMapping("/{id}")
    public Chambre updateChambre(@PathVariable Long id, @RequestBody Chambre chambre) {
        chambre.setIdChambre(id);
        return chambreService.updateChambre(chambre);
    }
    @Operation(summary = "Delete a chambre by ID")
    @DeleteMapping("/{id}")
    public void deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
    }

    @Operation(summary = "Get all chambres")
    @GetMapping
    public List<Chambre> getAllChambres() {
        return chambreService.retriveAllChambres();
    }

    @GetMapping("/disponibles/{nomUniversite}/{type}")
    public List<Chambre> getChambresDisponibles(
            @PathVariable String nomUniversite,
            @PathVariable TypeChambre type
    ) {
        return chambreService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }


    @GetMapping("/par-bloc-et-type")
    public List<Chambre> getChambresParBlocEtType(
            @RequestParam long idBloc,
            @RequestParam TypeChambre typeC
    ) {
        return chambreService.getChambresParBlocEtType(idBloc, typeC);
    }

    @GetMapping("/par-bloc-et-type-q")
    public List<Chambre> getChambresParBlocEtTypeQ(
            @RequestParam long idBloc,
            @RequestParam TypeChambre typeC
    ) {
        return chambreService.getChambresParBlocEtTypeQ(idBloc, typeC);
    }

    @Operation(summary = "Obtenir toutes les chambres d'une université")
    @GetMapping("/universite/{nomUniversite}")
    public List<Chambre> getChambresParNomUniversite(@PathVariable String nomUniversite) {
        return chambreService.getChambresParNomUniversite(nomUniversite);
    }
//    @Scheduled(fixedDelay = 60000)
//    public void runCleanup() {
//        log.info("Running scheduled cleanup..."); //@EnableScheduling in main app class
//    }
//    @Scheduled(fixedRate = 60000)
//    public void fixedRateMethod() {
//        log.info("Method with fixed Rate"); //@EnableScheduling in main app class
//    }
//
//    @Scheduled(cron = "15 * * * * *")
//    public void task1() {
//        log.info("15 of every minute");
//    }
//
//    @Scheduled(cron = "*/15 * * * * *")
//    public void task2() {
//        log.info("Runs every 15 seconds");
//    }
//
//    @Scheduled(cron = "0/15 * * * * *")
//    public void task3() {
//        log.info("15 seconds starting at second 0");
//    }
//
//    @Scheduled(cron = "0 0/30 11 * * *")
//    public void task4() {
//        log.info("Runs at 11:00 and 11:30");
//    }
//
//    @Scheduled(cron = "0 0 8 * 4 *")
//    public void task5() {
//        log.info("Runs every day of April at 08:00");
//    }
//
//    @Scheduled(cron = "0 0 9 ? 2 SUN,TUE")
//    public void task6() {
//        log.info("Runs at 09:00 on Sundays + Tuesdays in February");
//    }

}
