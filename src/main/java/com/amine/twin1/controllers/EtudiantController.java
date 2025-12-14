package com.amine.twin1.controllers;

import com.amine.twin1.entities.Etudiant;
import com.amine.twin1.services.IEtudiantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Etudiant")
@RestController
@RequestMapping("/etudiant")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EtudiantController {

    private final IEtudiantService etudiantService;

    @Operation(summary = "Add multiple students")
    @PostMapping("/all")
    public List<Etudiant> addEtudiants(@RequestBody List<Etudiant> etudiants) {
        return etudiantService.addEtudiants(etudiants);
    }

    @Operation(summary = "Get all students")
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }

    @Operation(summary = "Get a student by ID")
    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable long id) {
        return etudiantService.retrieveEtudiant(id);
    }

    @Operation(summary = "Update a student")
    @PutMapping("/{id}")
    public Etudiant updateEtudiant(@PathVariable long id, @RequestBody Etudiant etudiant) {
        etudiant.setIdEtudiant(id);
        return etudiantService.updateEtudiant(etudiant);
    }

    @Operation(summary = "Delete a student by ID")
    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable long id) {
        etudiantService.removeEtudiant(id);
    }
}
