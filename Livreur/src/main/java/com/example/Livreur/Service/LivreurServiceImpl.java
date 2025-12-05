package com.example.Livreur.Service;


import com.example.Livreur.Entity.Livreur;
import com.example.Livreur.Repository.LivreurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivreurServiceImpl implements LivreurService {

    private final LivreurRepository livreurRepository;

    public LivreurServiceImpl(LivreurRepository livreurRepository) {
        this.livreurRepository = livreurRepository;
    }

    @Override
    public Livreur addLivreur(Livreur livreur) {
        return livreurRepository.save(livreur);
    }

    @Override
    public Livreur updateLivreur(int id, Livreur livreur) {
        Livreur existing = livreurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livreur non trouvé"));

        existing.setNom(livreur.getNom());
        existing.setSecteur(livreur.getSecteur());
        existing.setCommandes(livreur.getCommandes());

        return livreurRepository.save(existing);
    }

    @Override
    public void deleteLivreur(int id) {
        livreurRepository.deleteById(id);
    }

    @Override
    public Livreur getLivreur(int id) {
        return livreurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livreur non trouvé"));
    }


    @Override
    public List<Livreur> getAllLivreurs() {
        return livreurRepository.findAll();
    }

}
