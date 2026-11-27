package tn.eprit.bahabouaicha4cce2.service.impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.Web.mapper.VehiculeMapper;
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
    private final VehiculeMapper vehiculeMapper;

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
    public VehiculeDTO getVehiculeDto(Long idVehicule) {
        Vehicule vehicule = iVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));

        // Nستعملou MapStruct hna
        return vehiculeMapper.toDto(vehicule);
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
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + idAgence));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    // 👇 7allina hedhi w 3awdna l'mapping b yeddina
    @Override
    public VehiculeDTO addVehiculeFromDTO(VehiculeDTO dto) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setTarifJournalier(dto.getTarif());

        if (dto.getNomAgence() != null && !dto.getNomAgence().isBlank()) {
            Agence agence = iAgenceRepository.findByNom(dto.getNomAgence())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Agence introuvable: " + dto.getNomAgence()));
            vehicule.setAgence(agence);
        }

        Vehicule saved = iVehiculeRepository.save(vehicule);

        // Nستعملou MapStruct bech nrj3ou DTO
        return vehiculeMapper.toDto(saved);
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

    //@Override
    //public VehiculeDTO toDto(Vehicule vehicule) {
    //VehiculeDTO dto = new VehiculeDTO();
    // dto.setImmatriculation(vehicule.getImmatriculation());
    //dto.setMarque(vehicule.getMarque());
    // dto.setModele(vehicule.getModele());
    // dto.setTarif(vehicule.getTarifJournalier());
    //if (vehicule.getAgence() != null) {
    //dto.setNomAgence(vehicule.getAgence().getNom());
    // }
    // return dto;
    //}
}