package tn.eprit.bahabouaicha4cce2.Web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.service.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService iVehiculeService;

    @PostMapping
    public Vehicule add(@RequestBody Vehicule vehicule) {
        return iVehiculeService.addVehicule(vehicule);
    }

    @GetMapping("/{id}")
    public Vehicule get(@PathVariable Long id) {
        return iVehiculeService.getVehicule(id);
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return iVehiculeService.getAllVehicules();
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return iVehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        iVehiculeService.deleteVehicule(id);
    }
}