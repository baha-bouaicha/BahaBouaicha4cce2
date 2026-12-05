package tn.eprit.bahabouaicha4cce2.Web.dto;

import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.StatutVehicule;
import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String nomAgence,              // 👈 Mel relation Agence
        List<String> equipements       // 👈 Libellés mte3 l'équipements
) {}