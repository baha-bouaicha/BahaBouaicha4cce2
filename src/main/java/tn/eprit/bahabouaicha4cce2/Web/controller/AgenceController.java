package tn.eprit.bahabouaicha4cce2.Web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.entity.Agence;
import tn.eprit.bahabouaicha4cce2.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agence", description = "Gestion des agences")
public class AgenceController {

    private final IAgenceService iAgenceService;

    @Operation(summary = "Ajouter une agence")
    @PostMapping
    public Agence add(@RequestBody Agence agence) {
        return iAgenceService.addAgence(agence);
    }

    @Operation(summary = "Récupérer une agence par id")
    @GetMapping("/{id}")
    public Agence get(@PathVariable Long id) {
        return iAgenceService.getAgence(id);
    }

    @Operation(summary = "Lister toutes les agences")
    @GetMapping
    public List<Agence> getAll() {
        return iAgenceService.getAllAgences();
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping("/{id}")
    public Agence update(@PathVariable Long id, @RequestBody Agence agence) {
        agence.setIdAgence(id);
        return iAgenceService.updateAgence(agence);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        iAgenceService.deleteAgence(id);
        return ResponseEntity.noContent().build();
    }
}