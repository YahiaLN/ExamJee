package com.example.exam1.metier;


import com.example.exam1.DAO.entities.Client;
import com.example.exam1.DAO.entities.Commande;
import com.example.exam1.DAO.entities.LigneCommande;
import com.example.exam1.DAO.entities.Produit;
import com.example.exam1.DAO.repositories.ClientRepository;
import com.example.exam1.DAO.repositories.CommandeRepository;
import com.example.exam1.DAO.repositories.LigneCommandeRepository;
import com.example.exam1.DAO.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CommandeServiceImpl implements IcommandeService{

    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private LigneCommandeRepository ligneCommandeRepository;

    @Override
    public Produit updateProductStock(Integer productId, int quantityChange) {
        Produit produit = produitRepository.findById(productId).orElse(null);

        produit.setQuantite(quantityChange);

        return produitRepository.save(produit);

    }

    @Override
    public Commande passerCommande(Integer clientId, List<LigneCommande> lignesCommande) {
        Client client = clientRepository.findById(clientId).orElse(null);

        Commande commande = new Commande();
        commande.setClient(client);

        commande.setLignesCommande(lignesCommande);
        commande = commandeRepository.save(commande);

        return commande;

    }

    @Override
    public List<Commande> getCommandeByClient(Integer clientId) {
        Client client = clientRepository.findById(clientId).orElse(null);

        List<Commande> commandes = client.getCommandes();

        return commandes;
    }












}
