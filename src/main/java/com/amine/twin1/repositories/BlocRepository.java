// BlocRepository.java
package com.amine.twin1.repositories;

import com.amine.twin1.entities.Bloc;
import com.amine.twin1.entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {
    List<Bloc> findByFoyer(Foyer foyer);
    List<Bloc> findByNomBlocContainingIgnoreCase(String nomBloc);
    List<Bloc> findByCapaciteBlocGreaterThanEqual(Long capacite);
}