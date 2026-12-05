package tn.eprit.bahabouaicha4cce2.Web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.Web.dto.*;
import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.StatutVehicule;
import tn.eprit.bahabouaicha4cce2.service.IVehiculeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
@Tag(name = "VehiculeBaha", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules (résumé)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() { return vehiculeService.findAll(); }

    @Operation(summary = "Détail d'un véhicule")
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) { return vehiculeService.findById(id); }

    @Operation(summary = "Créer un véhicule")
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    // ===== Keywords =====
    @Operation(summary = "K1: par marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "K2: par catégorie et statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3: tarif entre min et max")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifEntre(min, max);
    }

    @Operation(summary = "K4: modèle contenant un mot-clé")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContenant(motCle);
    }

    @Operation(summary = "K5: liste de catégories (ex. CITADINE,SUV)")
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @Operation(summary = "K6: immatriculation existe ?")
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean existe(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "K7: nombre de véhicules par statut")
    @GetMapping("/recherche/count/{statut}")
    public long count(@PathVariable StatutVehicule statut) { return vehiculeService.countByStatut(statut); }

    @Operation(summary = "K8: les 3 moins chers")
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> troisMoinsChers() { return vehiculeService.findTroisMoinsChers(); }

    @Operation(summary = "K9: véhicules d'une agence")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @Operation(summary = "K10: véhicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> sansAgence() { return vehiculeService.findSansAgence(); }

    // ===== Jointures =====
    @Operation(summary = "J1: véhicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @Operation(summary = "J2: véhicules ayant un équipement")
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @Operation(summary = "J3: véhicules avec au moins N équipements")
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> avecAuMoinsN(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4: véhicules réservés par un client")
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> reservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @Operation(summary = "J5: véhicules jamais réservés")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> jamaisReserves() { return vehiculeService.findJamaisReserves(); }

    @Operation(summary = "J6: véhicules en maintenance à une date (yyyy-MM-dd)")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> enMaintenance(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J8: nombre de véhicules par agence")
    @GetMapping("/stats/agences")
    public List<NbVehiculesAgenceDTO> compterParAgence() { return vehiculeService.compterParAgence(); }
}