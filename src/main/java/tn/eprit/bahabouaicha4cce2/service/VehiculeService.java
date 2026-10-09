
package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.repository.VehiculeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehiculeService {
    private final VehiculeRepository repo;

    public VehiculeService(VehiculeRepository repo) {
        this.repo = repo;
    }

    public List<Vehicule> getAll() {
        return repo.findAll();
    }

    public Vehicule getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Vehicule save(Vehicule v) {
        return repo.save(v);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}