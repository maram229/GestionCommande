package com.example.Livreur.Models;

import com.example.Commande.Entity.Commande;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

public class ResponseModel {

        private int id;
        private String nom;
        private String secteur;
        private List<Commande> commandes;
    }


