package com.example.Livreur.Models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Commande {

    private String nomClient;
    private String date;
    private String location;
    private int idLivreur;
}

