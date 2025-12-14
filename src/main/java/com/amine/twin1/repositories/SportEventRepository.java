package com.amine.twin1.repositories;

import com.amine.twin1.entities.SportEvent;
import com.amine.twin1.entities.SportType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SportEventRepository extends JpaRepository<SportEvent, Long> {
    List<SportEvent> findByTypeIn(List<SportType> types);
    SportEvent findByType(SportType type);
}
