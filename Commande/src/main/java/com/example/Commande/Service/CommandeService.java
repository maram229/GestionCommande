package com.example.Commande.Service;

import com.example.Commande.Entity.Commande;
import java.util.List;

public interface CommandeService {

    Commande addCommande(Commande commande);
    Commande updateCommande(int id, Commande commande);
    void deleteCommande(int id);
    Commande getCommande(int id);
    List<Commande> getAllCommandes();
}
