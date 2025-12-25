package com.example.exam1.Web;


import com.example.exam1.DAO.entities.Client;
import com.example.exam1.DAO.entities.Commande;
import com.example.exam1.DAO.entities.LigneCommande;
import com.example.exam1.DAO.entities.Produit;
import com.example.exam1.DAO.repositories.ClientRepository;
import com.example.exam1.metier.IcommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CommandeController {

    @Autowired
    private IcommandeService commandeService;
    @Autowired
    private ClientRepository clientRepository;

    @PostMapping("/commandes/nouvelle")
    public Commande passerCommande(@RequestParam("clientId") Integer clientId,
                                   @RequestBody List<LigneCommande> lignesCommande) {
        return commandeService.passerCommande(clientId, lignesCommande);
    }

    @GetMapping("/clients/{clientId}/commandes")
    public String getCommandeByClient(@PathVariable Integer clientId, Model model) {
        Client client = clientRepository.findById(clientId).get();
        model.addAttribute("client", client);
        model.addAttribute("commandes", client.getCommandes());
        return "historiqueCommandesClient";
    }

    @PutMapping("/produits/{productId}/stock")
    public Produit updateProductStock(@PathVariable("productId") Integer productId,
                                      @RequestParam("Quantity") int quantityChange) {
        return commandeService.updateProductStock(productId, quantityChange);
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/clients/1/commandes";
    }


}