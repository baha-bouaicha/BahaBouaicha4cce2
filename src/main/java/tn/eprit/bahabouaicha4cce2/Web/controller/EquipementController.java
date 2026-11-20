package tn.eprit.bahabouaicha4cce2.Web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.entity.Equipement;
import tn.eprit.bahabouaicha4cce2.service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
@Tag(name = "Equipement", description = "Gestion des équipements")
public class EquipementController {

    private final IEquipementService iEquipementService;

    @Operation(summary = "Ajouter un équipement")
    @PostMapping
    public Equipement add(@RequestBody Equipement equipement) {
        return iEquipementService.addEquipement(equipement);
    }

    @Operation(summary = "Récupérer un équipement par id")
    @GetMapping("/{id}")
    public Equipement get(@PathVariable Long id) {
        return iEquipementService.getEquipement(id);
    }

    @Operation(summary = "Lister tous les équipements")
    @GetMapping
    public List<Equipement> getAll() {
        return iEquipementService.getAllEquipements();
    }

    @Operation(summary = "Modifier un équipement")
    @PutMapping("/{id}")
    public Equipement update(@PathVariable Long id, @RequestBody Equipement equipement) {
        equipement.setIdEquipement(id);
        return iEquipementService.updateEquipement(equipement);
    }

    @Operation(summary = "Supprimer un équipement")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        iEquipementService.deleteEquipement(id);
        return ResponseEntity.noContent().build();
    }
}