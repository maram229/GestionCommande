package com.example.Commande.Service;

import com.example.Commande.Entity.Commande;
import com.example.Commande.Repository.CommandeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommandeServiceImpl implements CommandeService {

    private final CommandeRepository commandeRepository;

    public CommandeServiceImpl(CommandeRepository commandeRepository) {
        this.commandeRepository = commandeRepository;
    }

    @Override
    public Commande addCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    @Override
    public Commande updateCommande(int id, Commande commande) {
        Commande existing = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));

        existing.setDate(commande.getDate());
        existing.setLocation(commande.getLocation());
        existing.setNomclient(commande.getNomclient());
        existing.setLivreurId(commande.getLivreurId());

        return commandeRepository.save(existing);
    }

    @Override
    public void deleteCommande(int id) {
        commandeRepository.deleteById(id);
    }

    @Override
    public Commande getCommande(int id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));
    }

    @Override
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }
}
