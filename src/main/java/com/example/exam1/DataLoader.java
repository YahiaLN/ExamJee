package com.example.exam1;

import com.example.exam1.DAO.entities.Client;
import com.example.exam1.DAO.entities.Commande;
import com.example.exam1.DAO.entities.LigneCommande;
import com.example.exam1.DAO.entities.Produit;
import com.example.exam1.DAO.repositories.ClientRepository;
import com.example.exam1.DAO.repositories.CommandeRepository;
import com.example.exam1.DAO.repositories.LigneCommandeRepository;
import com.example.exam1.DAO.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private LigneCommandeRepository ligneCommandeRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create test client
        Client client = new Client();
        client.setNom("Mohammed");
        client.setEmail("mohammed@email.com");
        client.setAdresse("Casablanca");
        clientRepository.save(client);

        // Create test products
        Produit p1 = new Produit();
        p1.setNom("Laptop");
        p1.setDescription("Dell Laptop");
        p1.setPrix(5000);
        p1.setQuantite(10);
        produitRepository.save(p1);

        Produit p2 = new Produit();
        p2.setNom("Mouse");
        p2.setDescription("Wireless Mouse");
        p2.setPrix(150);
        p2.setQuantite(50);
        produitRepository.save(p2);

        // Create test commande 1
        Commande commande1 = new Commande();
        commande1.setClient(client);
        commande1.setStatus("EN_COURS");
        commandeRepository.save(commande1);

        LigneCommande ligne1 = new LigneCommande();
        ligne1.setCommande(commande1);
        ligne1.setProduit(p1);
        ligne1.setQuantite(2);
        ligneCommandeRepository.save(ligne1);

        LigneCommande ligne2 = new LigneCommande();
        ligne2.setCommande(commande1);
        ligne2.setProduit(p2);
        ligne2.setQuantite(3);
        ligneCommandeRepository.save(ligne2);

        // Create test commande 2
        Commande commande2 = new Commande();
        commande2.setClient(client);
        commande2.setStatus("LIVREE");
        commandeRepository.save(commande2);

        LigneCommande ligne3 = new LigneCommande();
        ligne3.setCommande(commande2);
        ligne3.setProduit(p1);
        ligne3.setQuantite(1);
        ligneCommandeRepository.save(ligne3);

        System.out.println("Test data with commandes loaded!");
    }
}