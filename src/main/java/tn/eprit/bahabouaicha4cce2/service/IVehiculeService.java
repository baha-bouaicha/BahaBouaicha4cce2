package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.Web.dto.*;
import tn.eprit.bahabouaicha4cce2.entity.CategorieVehicule;
import tn.eprit.bahabouaicha4cce2.entity.StatutVehicule;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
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

    // ==========================================
    // 2. Étape 4 (DTOs)
    // ==========================================
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // ==========================================
    // 3. Étape 6 : Keywords (K1 -> K10)
    // ==========================================
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // ==========================================
    // 4. Étape 7 : Jointures JPQL (J1 -> J8)
    // ==========================================
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}