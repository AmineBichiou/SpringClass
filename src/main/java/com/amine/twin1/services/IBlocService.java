package com.amine.twin1.services;

import com.amine.twin1.entities.Bloc;
import java.util.List;

public interface IBlocService {
    List<Bloc> retrieveBlocs();
    Bloc addBloc(Bloc bloc);
    Bloc updateBloc(Bloc bloc);
    Bloc retrieveBloc(long idBloc);
    void removeBloc(long idBloc);
    Bloc affecterChambresABloc(List<Long> numChambre, long idBloc);
}
