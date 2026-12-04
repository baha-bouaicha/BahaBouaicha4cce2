package tn.eprit.bahabouaicha4cce2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max);
}