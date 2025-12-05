package com.example.Livreur.Client;

import com.example.Commande.Entity.Commande;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;

@FeignClient(name = "commande-api", url = "http://localhost:8082/api/commandes")
public interface LivreurClient {
    @GetMapping("/livreur/{livreurId}")
    List<Commande> commandesAvecLivreur(@PathVariable("livreurId") int livreurId);
}
