package com.amine.twin1.services;

import com.amine.twin1.entities.Foyer;
import com.amine.twin1.entities.Universite;

import java.util.List;

public interface IUniversiteService {

    List<Universite> retrieveAllUniversities();
    Universite addUniversite(Universite u);
    Universite updateUniversite(Universite u);
    Universite retrieveUniversite(long idUniversite);
    void removeUniversite(long idUniversite);
    Universite affecterFoyerToUniversite(Universite universite);
    Universite affecterFoyerToUniversite(long universiteId, long foyerId);
    Universite desaffecterFoyerAUniversite(long idUniversite);
}
