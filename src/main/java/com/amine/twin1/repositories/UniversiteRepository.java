// UniversiteRepository.java
package com.amine.twin1.repositories;

import com.amine.twin1.entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    List<Universite> findByNomUniversiteContainingIgnoreCase(String nom);
    Universite findByAdresse(String adresse);
    Universite findByNomUniversite(String nomUniversite);


}