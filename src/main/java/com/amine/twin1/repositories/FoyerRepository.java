// FoyerRepository.java
package com.amine.twin1.repositories;

import com.amine.twin1.entities.Foyer;
import com.amine.twin1.entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {
    Foyer findByNomFoyer(String nomFoyer);
    Optional<Foyer> findByUniversite(Universite universite);
    Optional<Foyer> findByUniversiteIdUniversite(Long idUniversite);
}