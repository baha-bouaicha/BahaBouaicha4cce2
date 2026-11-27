package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    VehiculeDTO getVehiculeDto(Long id);                 // 👈 mawjouda fil impl b @Override
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);
    VehiculeDTO addVehiculeFromDTO(VehiculeDTO dto);      // 👈 baddel return type l VehiculeDTO

    Vehicule assignToAgence(Long idVehicule, Long idAgence);
    Vehicule unassignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement);
    Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement);

    //VehiculeDTO toDto(Vehicule vehicule);                 // 👈 b9at (impl fiha @Override)
}