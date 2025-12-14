package com.amine.twin1.controllers;

import com.amine.twin1.entities.Bloc;
import com.amine.twin1.services.IBlocService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Bloc")
@RestController
@RequestMapping("/bloc")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BlocController {

    private final IBlocService blocService;

    @Operation(summary = "Add a new bloc")
    @PostMapping
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }

    @Operation(summary = "Get all blocs")
    @GetMapping
    public List<Bloc> getAllBlocs() {
        return blocService.retrieveBlocs();
    }

    @Operation(summary = "Get a bloc by ID")
    @GetMapping("/{id}")
    public Bloc getBlocById(@PathVariable long id) {
        return blocService.retrieveBloc(id);
    }

    @Operation(summary = "Update a bloc")
    @PutMapping("/{id}")
    public Bloc updateBloc(@PathVariable long id, @RequestBody Bloc bloc) {
        bloc.setIdBloc(id);
        return blocService.updateBloc(bloc);
    }

    @Operation(summary = "Delete a bloc")
    @DeleteMapping("/{id}")
    public void deleteBloc(@PathVariable long id) {
        blocService.removeBloc(id);
    }

    @Operation(summary = "Affecter des chambres à un bloc")
    @PostMapping("/{idBloc}/affecter-chambres")
    public Bloc affecterChambresABloc(
            @PathVariable long idBloc,
            @RequestBody List<Long> numChambres
    ) {
        return blocService.affecterChambresABloc(numChambres, idBloc);
    }
}
