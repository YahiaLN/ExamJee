package com.example.exam1.metier;

import com.example.exam1.DAO.entities.Commande;
import com.example.exam1.DAO.entities.LigneCommande;
import com.example.exam1.DAO.entities.Produit;

import java.util.List;

public interface IcommandeService {
    public Produit updateProductStock(Integer productId, int quantityChange);
    public Commande passerCommande(Integer clientId, List<LigneCommande> lignesCommande);
    public List<Commande> getCommandeByClient(Integer clientId);
}
