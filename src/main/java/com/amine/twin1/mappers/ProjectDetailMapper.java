package com.amine.twin1.mappers;


import com.amine.twin1.dto.ProjectDetailsDTO;
import com.amine.twin1.entities.ProjectDetail;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProjectDetailMapper {

    ProjectDetailMapper INSTANCE = Mappers.getMapper(ProjectDetailMapper.class);

    ProjectDetailsDTO toDTO(ProjectDetail entity);

    ProjectDetail toEntity(ProjectDetailsDTO dto);
}
