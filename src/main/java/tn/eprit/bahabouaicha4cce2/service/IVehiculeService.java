package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    VehiculeDTO getVehiculeDto(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);
    VehiculeDTO addVehiculeFromDTO(VehiculeDTO dto);

    Vehicule assignToAgence(Long idVehicule, Long idAgence);
    Vehicule unassignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement);
    Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement);

    List<Vehicule> listerVehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> listerVehiculesParCategorieEtTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    void alert();
}