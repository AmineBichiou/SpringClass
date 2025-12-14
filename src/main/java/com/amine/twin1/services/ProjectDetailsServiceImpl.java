package com.amine.twin1.services;

import com.amine.twin1.dto.ProjectDetailsDTO;
import com.amine.twin1.entities.ProjectDetail;
import com.amine.twin1.mappers.ProjectDetailMapper;
import com.amine.twin1.repositories.ProjectDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProjectDetailsServiceImpl {

    private final ProjectDetailRepository projectDetailRepository;
    private final ProjectDetailMapper mapper;

    public ProjectDetailsDTO setDetailsProject(Long id) {
        ProjectDetail detail = projectDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ProjectDetail not found for id: " + id));
        return mapper.toDTO(detail);
    }

    public ProjectDetailsDTO createProject(ProjectDetailsDTO dto) {
        ProjectDetail entity = mapper.toEntity(dto);
        projectDetailRepository.save(entity);
        return mapper.toDTO(entity);
    }

    public void deleteProject(Long id) {
        ProjectDetail project = projectDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ProjectDetail not found for id: " + id));
        projectDetailRepository.delete(project);
    }

    public ProjectDetailsDTO updateProject(Long id, ProjectDetailsDTO dto) {
        ProjectDetail project = projectDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ProjectDetail not found for id: " + id));

        // MapStruct ne fait pas update automatique → on remplit manuellement
        project.setTechnologie(dto.getTechnologie());
        project.setDateDebut(dto.getDateDebut());

        projectDetailRepository.save(project);
        return mapper.toDTO(project);
    }
}
