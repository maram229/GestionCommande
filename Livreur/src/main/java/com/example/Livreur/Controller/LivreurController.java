package com.example.Livreur.Controller;

import com.example.Livreur.Entity.Livreur;
import com.example.Livreur.Models.ResponseModel;
import com.example.Livreur.Service.LivreurService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livreurs")
public class LivreurController {

    private final LivreurService livreurService;

    public LivreurController(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @PostMapping
    public Livreur addLivreur(@RequestBody Livreur livreur) {
        return livreurService.addLivreur(livreur);
    }

    @PutMapping("/{id}")
    public Livreur updateLivreur(@PathVariable int id, @RequestBody Livreur livreur) {
        return livreurService.updateLivreur(id, livreur);
    }

    @DeleteMapping("/{id}")
    public void deleteLivreur(@PathVariable int id) {
        livreurService.deleteLivreur(id);
    }

    @GetMapping("/{id}")
    public Livreur getLivreur(@PathVariable int id) {
        return livreurService.getLivreur(id);
    }

    @GetMapping
    public List<Livreur> getAllLivreurs() {
        return livreurService.getAllLivreurs();
    }

}
