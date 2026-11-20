package tn.eprit.bahabouaicha4cce2.service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.eprit.bahabouaicha4cce2.entity.Equipement;
import tn.eprit.bahabouaicha4cce2.repository.IEquipementRepository;
import tn.eprit.bahabouaicha4cce2.service.IEquipementService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServices implements IEquipementService {

    private final IEquipementRepository iEquipementRepository;

    @Override
    public Equipement addEquipement(Equipement equipement) {
        return iEquipementRepository.save(equipement);
    }

    @Override
    public Equipement getEquipement(Long id) {
        return iEquipementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable: " + id));
    }

    @Override
    public Equipement updateEquipement(Equipement equipement) {
        if (!iEquipementRepository.existsById(equipement.getIdEquipement())) {
            throw new EntityNotFoundException("Equipement introuvable: " + equipement.getIdEquipement());
        }
        return iEquipementRepository.save(equipement);
    }

    @Override
    public void deleteEquipement(Long id) {
        if (!iEquipementRepository.existsById(id)) {
            throw new EntityNotFoundException("Equipement introuvable: " + id);
        }
        iEquipementRepository.deleteById(id);
    }

    @Override
    public List<Equipement> getAllEquipements() {
        return iEquipementRepository.findAll();
    }
}