package tn.eprit.bahabouaicha4cce2.Web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.service.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "VehiculeBaha", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService iVehiculeService;

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public Vehicule add(@RequestBody Vehicule vehicule) {
        return iVehiculeService.addVehicule(vehicule);
    }

    @Operation(summary = "Récupérer un véhicule par id")
    @GetMapping("/{id}")
    public Vehicule get(@PathVariable Long id) {
        return iVehiculeService.getVehicule(id);
    }

    @Operation(summary = "Lister tous les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée avec succès")
    @GetMapping
    public List<Vehicule> getAll() {
        return iVehiculeService.getAllVehicules();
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