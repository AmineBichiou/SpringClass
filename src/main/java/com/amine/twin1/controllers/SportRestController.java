package com.amine.twin1.controllers;

import com.amine.twin1.dto.ProjectDetailsDTO;
import com.amine.twin1.entities.Category;
import com.amine.twin1.entities.SportEvent;
import com.amine.twin1.entities.SportType;
import com.amine.twin1.entities.User;
import com.amine.twin1.services.ISportService;
import com.amine.twin1.services.ProjectDetailsServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sport")
@RequiredArgsConstructor
public class SportRestController {

    private final ISportService service;

    @PostMapping("/addUser")
    public User addUser(@RequestBody User u) {
        return service.addUser(u);
    }

    @PostMapping("/addEvent")
    public SportEvent addEvent(@RequestBody SportEvent s) {
        return service.addSportEventAndTicket(s);
    }

    @PostMapping("/assign/{cin}")
    public void assign(@RequestBody List<SportType> types, @PathVariable Long cin) {
        service.assignSportEventToUser(types, cin);
    }

    @GetMapping("/total")
    public float total(@RequestParam String name, @RequestParam Category category) {
        return service.calculateTotalSpent(name, category);
    }

    @PostMapping("/unassign")
    public void unassign(@RequestBody List<Category> categories, @RequestParam SportType type) {
        service.unassignTicketFromSportEvent(categories, type);
    }
}
