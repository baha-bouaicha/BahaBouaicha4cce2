package tn.eprit.bahabouaicha4cce2.Web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.service.IVehiculeService;


import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "VehiculeBaha", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService iVehiculeService;

    @Operation(summary = "Ajouter un véhicule (entité)")
    @PostMapping
    public Vehicule add(@RequestBody Vehicule vehicule) {
        return iVehiculeService.addVehicule(vehicule);
    }

    @Operation(summary = "Ajouter un véhicule à partir d'un DTO")
    @PostMapping("/dto")
    public VehiculeDTO addFromDto(@RequestBody VehiculeDTO dto) {
        return iVehiculeService.addVehiculeFromDTO(dto);
    }

    @Operation(summary = "Récupérer un véhicule par id (entité)")
    @GetMapping("/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return iVehiculeService.getVehicule(id);
    }

    @Operation(summary = "Récupérer un véhicule par id (DTO)")
    @GetMapping("/{id}/dto")
    public VehiculeDTO getVehiculeDto(@PathVariable Long id) {
        return iVehiculeService.getVehiculeDto(id);
    }

    @Operation(summary = "Lister tous les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<Vehicule> getAll() {
        return iVehiculeService.getAllVehicules();
    }

    @Operation(summary = "Lister les véhicules par catégorie")
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> listerVehiculesParCategorie(@PathVariable CategorieVehicule categorie) {
        return iVehiculeService.listerVehiculesParCategorie(categorie);
    }

    @Operation(summary = "Lister les véhicules par catégorie et tarif (entre min et max)")
    @GetMapping("/categorie/{categorie}/tarif")
    public List<Vehicule> listerParCategorieEtTarif(
            @PathVariable CategorieVehicule categorie,
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        return iVehiculeService.listerVehiculesParCategorieEtTarif(categorie, min, max);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return iVehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        iVehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/assign-to-agence/{idAgence}")
    public Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Désaffecter un véhicule d'une agence")
    @PutMapping("/{idVehicule}/unassign-to-agence/{idAgence}")
    public Vehicule unassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeService.unassignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/{idVehicule}/assign-equipement/{idEquipement}")
    public Vehicule assignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeService.assignEquipementToVehicule(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/{idVehicule}/unassign-equipement/{idEquipement}")
    public Vehicule unassignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeService.unassignEquipementFromVehicule(idVehicule, idEquipement);
    }


}