package tn.eprit.bahabouaicha4cce2.service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.eprit.bahabouaicha4cce2.entity.Agence;
import tn.eprit.bahabouaicha4cce2.entity.Equipement;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.repository.IAgenceRepository;
import tn.eprit.bahabouaicha4cce2.repository.IEquipementRepository;
import tn.eprit.bahabouaicha4cce2.repository.IVehiculeRepository;
import tn.eprit.bahabouaicha4cce2.service.IVehiculeService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeService {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + id));
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        if (!iVehiculeRepository.existsById(vehicule.getIdVehicule())) {
            throw new EntityNotFoundException("Vehicule introuvable: " + vehicule.getIdVehicule());
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        if (!iVehiculeRepository.existsById(id)) {
            throw new EntityNotFoundException("Vehicule introuvable: " + id);
        }
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = iVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + idAgence));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = iVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        if (vehicule.getAgence() != null
                && vehicule.getAgence().getIdAgence().equals(idAgence)) {
            vehicule.setAgence(null);
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = iVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable: " + idEquipement));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = iVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
        return iVehiculeRepository.save(vehicule);
    }
}