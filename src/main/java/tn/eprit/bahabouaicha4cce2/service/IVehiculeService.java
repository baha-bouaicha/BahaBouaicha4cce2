package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule getVehicule(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();

    Vehicule assignToAgence(Long idVehicule, Long idAgence);
    Vehicule unassignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement);
    Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement);
}