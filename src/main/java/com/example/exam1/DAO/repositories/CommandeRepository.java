package com.example.exam1.DAO.repositories;

import com.example.exam1.DAO.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CommandeRepository extends JpaRepository<Commande, Integer> {
}
