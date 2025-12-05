package com.example.Livreur.Entity;

import com.example.Commande.Entity.Commande;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Livreur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nom;
    private String secteur;

    @OneToMany(mappedBy = "livreur")
    @JsonIgnore
    private List<Commande> commandes;


    public Livreur() {

    }

    public Livreur(int id, String nom, String secteur, List<Commande> commandes) {
        this.id = id;
        this.nom = nom;
        this.secteur = secteur;
        this.commandes = commandes;
    }

    public Livreur(String nom, String secteur) {
        this.nom = nom;
        this.secteur = secteur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSecteur() {
        return secteur;
    }

    public void setSecteur(String secteur) {
        this.secteur = secteur;
    }

    public List<Commande> getCommandes() {
        return commandes;
    }

    public void setCommandes(List<Commande> commandes) {
        this.commandes = commandes;
    }
}
