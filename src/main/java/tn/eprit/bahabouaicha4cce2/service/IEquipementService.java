package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.entity.Equipement;

import java.util.List;

public interface IEquipementService {
    Equipement addEquipement(Equipement equipement);
    Equipement getEquipement(Long id);
    Equipement updateEquipement(Equipement equipement);
    void deleteEquipement(Long id);
    List<Equipement> getAllEquipements();
}