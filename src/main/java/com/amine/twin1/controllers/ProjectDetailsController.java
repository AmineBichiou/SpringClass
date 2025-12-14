package com.amine.twin1.controllers;

import com.amine.twin1.dto.ProjectDetailsDTO;
import com.amine.twin1.services.ProjectDetailsServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "ProjectDetails")

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectDetailsController {

    private final ProjectDetailsServiceImpl projectDetailsService;

    @GetMapping("/{id}/details")
    public ProjectDetailsDTO getProjectDetails(@PathVariable("id") Long id) {
        return projectDetailsService.setDetailsProject(id);
    }

    @PostMapping
    public ProjectDetailsDTO addProject(@RequestBody ProjectDetailsDTO dto) {
        return projectDetailsService.createProject(dto);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        projectDetailsService.deleteProject(id);
        return "Project with ID " + id + " has been deleted successfully.";
    }
    @PutMapping("/{id}")
    public ProjectDetailsDTO updateProject(@PathVariable Long id, @RequestBody ProjectDetailsDTO dto) {
        return projectDetailsService.updateProject(id, dto);
    }


}
