package com.amine.twin1.controllers;


import com.amine.twin1.entities.CentreCommercial;
import com.amine.twin1.entities.Chambre;
import com.amine.twin1.services.CentreServiceImpl;
import com.amine.twin1.services.ICentreService;
import com.amine.twin1.services.IChambreService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name="Centre")
@RestController
@RequestMapping("/c")
@RequiredArgsConstructor
public class CentreCommmercialController {
    private final ICentreService cs;
    @PostMapping
    public void ajoutCentre(@RequestBody CentreCommercial Centre) {
        cs.ajoutCentre(Centre);
    }
}
