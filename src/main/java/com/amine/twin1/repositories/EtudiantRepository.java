// EtudiantRepository.java
package com.amine.twin1.repositories;

import com.amine.twin1.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> findByNomEtContainingIgnoreCase(String nom);
    List<Etudiant> findByPrenomEtContainingIgnoreCase(String prenom);
    List<Etudiant> findByEcole(String ecole);
    Etudiant findByCin(Long cin);
}