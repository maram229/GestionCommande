package com.example.Livreur.Service;

import com.example.Livreur.Entity.Livreur;
import java.util.List;

public interface LivreurService {

    Livreur addLivreur(Livreur livreur);
    Livreur updateLivreur(int id, Livreur livreur);
    void deleteLivreur(int id);
    Livreur getLivreur(int id);
    List<Livreur> getAllLivreurs();
}
