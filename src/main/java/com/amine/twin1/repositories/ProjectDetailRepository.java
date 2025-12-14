
package com.amine.twin1.repositories;
import com.amine.twin1.entities.ProjectDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProjectDetailRepository extends JpaRepository<ProjectDetail, Long> {
    Optional<ProjectDetail> getProjectDetailById(Long id);
}
