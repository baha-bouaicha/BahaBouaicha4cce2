package tn.eprit.bahabouaicha4cce2.controller;

import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.service.VehiculeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {
    private final VehiculeService service;

    public VehiculeController(VehiculeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Vehicule getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Vehicule add(@RequestBody Vehicule v) {
        return service.save(v);
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule v) {
        v.setIdVehicule(id);
        return service.save(v);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}