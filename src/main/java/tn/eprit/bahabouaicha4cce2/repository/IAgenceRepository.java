package tn.eprit.bahabouaicha4cce2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.eprit.bahabouaicha4cce2.entity.Agence;

import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // 👇 Zidna hedhi bech l'erreur fil VehiculeServices yemchi
    Optional<Agence> findByNom(String nom);
}