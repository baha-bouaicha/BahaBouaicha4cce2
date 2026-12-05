package tn.eprit.bahabouaicha4cce2.service.impls;

import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.ExcludeSuperclassListeners;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;
import lombok.extern.slf4j.Slf4j; // 👈 Zid hedha lil logger
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.Web.mapper.VehiculeMapper;
import tn.eprit.bahabouaicha4cce2.entity.Agence;
import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.Equipement;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;
import tn.eprit.bahabouaicha4cce2.repository.IAgenceRepository;
import tn.eprit.bahabouaicha4cce2.repository.IEquipementRepository;
import tn.eprit.bahabouaicha4cce2.repository.IVehiculeRepository;
import tn.eprit.bahabouaicha4cce2.service.IVehiculeService;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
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
    @Transactional(readOnly = true)
    public Vehicule getVehicule(Long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + id));
    }

    @Override
    public VehiculeDTO getVehiculeDto(Long idVehicule) {
        return vehiculeMapper.toDto(getVehicule(idVehicule));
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

    @Override
    public VehiculeDTO addVehiculeFromDTO(VehiculeDTO dto) {
        // 👇 Hna baddelna b MapStruct kima tlebt 9bal
        Vehicule vehicule = vehiculeMapper.toEntity(dto);

        if (dto.getNomAgence() != null && !dto.getNomAgence().isBlank()) {
            Agence agence = iAgenceRepository.findByNom(dto.getNomAgence())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Agence introuvable: " + dto.getNomAgence()));
            vehicule.setAgence(agence);
        }

        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + idAgence));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        if (vehicule.getAgence() != null
                && vehicule.getAgence().getIdAgence().equals(idAgence)) {
            vehicule.setAgence(null);
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable: " + idEquipement));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> listerVehiculesParCategorie(CategorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> listerVehiculesParCategorieEtTarif(
            CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }
    @Scheduled(cron = "0 0 8 2 * MON")
    @Override
    public void alert() {
        log.info("ALERT");
    }
}