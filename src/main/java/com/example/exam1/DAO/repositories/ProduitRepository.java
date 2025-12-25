package com.example.exam1.DAO.repositories;

import com.example.exam1.DAO.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
