package com.amine.twin1.controllers;

import com.amine.twin1.entities.Universite;
import com.amine.twin1.entities.Foyer;
import com.amine.twin1.services.IUniversiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Universite")
@RestController
@RequestMapping("/universite")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UniversiteController {

    private final IUniversiteService universiteService;

    @Operation(summary = "Add a new universite")
    @PostMapping
    public Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.addUniversite(universite);
    }

    @Operation(summary = "Get all universites")
    @GetMapping
    public List<Universite> getAllUniversites() {
        return universiteService.retrieveAllUniversities();
    }

    @Operation(summary = "Get a universite by ID")
    @GetMapping("/{id}")
    public Universite getUniversiteById(@PathVariable long id) {
        return universiteService.retrieveUniversite(id);
    }

    @Operation(summary = "Update an existing universite")
    @PutMapping("/{id}")
    public Universite updateUniversite(@PathVariable long id, @RequestBody Universite universite) {
        universite.setIdUniversite(id);
        return universiteService.updateUniversite(universite);
    }

    @Operation(summary = "Delete a universite by ID")
    @DeleteMapping("/{id}")
    public void deleteUniversite(@PathVariable long id) {
        universiteService.removeUniversite(id);
    }

    @Operation(summary = "Affecter un foyer à une université (objet complet)")
    @PostMapping("/assign-foyer")
    public Universite affecterFoyerToUniversite(@RequestBody Universite universite) {
        return universiteService.affecterFoyerToUniversite(universite);
    }

    @Operation(summary = "Affecter un foyer via IDs")
    @PostMapping("/{universiteId}/foyer/{foyerId}")
    public Universite affecterFoyerToUniversite(
            @PathVariable long universiteId,
            @PathVariable long foyerId) {

        return universiteService.affecterFoyerToUniversite(universiteId, foyerId);
    }
    @Operation(summary = "Désaffecter le foyer d'une universite")
    @PutMapping("/{id}/desaffecter-foyer")
    public Universite desaffecterFoyer(@PathVariable long id) {
        return universiteService.desaffecterFoyerAUniversite(id);
    }

}
