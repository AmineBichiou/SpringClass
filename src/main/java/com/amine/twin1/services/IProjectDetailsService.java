package com.amine.twin1.services;

import com.amine.twin1.dto.ProjectDetailsDTO;
import java.util.List;

public interface IProjectDetailsService {
    ProjectDetailsDTO create(ProjectDetailsDTO dto);
    List<ProjectDetailsDTO> getAll();
    ProjectDetailsDTO getById(String projectId);
    ProjectDetailsDTO update(String projectId, ProjectDetailsDTO dto);
    void delete(String projectId);
}

