package com.amine.twin1.controllers;

import com.amine.twin1.entities.Foyer;
import com.amine.twin1.services.IFoyerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Foyer")
@RestController
@RequestMapping("/foyer")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FoyerController {

    private final IFoyerService foyerService;

    @Operation(summary = "Add a new foyer")
    @PostMapping
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @Operation(summary = "Get all foyers")
    @GetMapping
    public List<Foyer> getAllFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    @Operation(summary = "Get a foyer by ID")
    @GetMapping("/{id}")
    public Foyer getFoyerById(@PathVariable Long id) {
        return foyerService.retrieveFoyer(id);
    }

    @Operation(summary = "Update a foyer")
    @PutMapping("/{id}")
    public Foyer updateFoyer(@PathVariable Long id, @RequestBody Foyer foyer) {
        foyer.setIdFoyer(id);
        return foyerService.updateFoyer(foyer);
    }

    @Operation(summary = "Delete a foyer by ID")
    @DeleteMapping("/{id}")
    public void deleteFoyer(@PathVariable Long id) {
        foyerService.removeFoyer(id);
    }

    @Operation(summary = "Ajouter un foyer et l'affecter à une université")
    @PostMapping("/add/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(
            @RequestBody Foyer foyer,
            @PathVariable long idUniversite) {
        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer, idUniversite);
    }
}
