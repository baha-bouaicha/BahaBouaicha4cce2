package tn.eprit.bahabouaicha4cce2.Web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeRequestDTO;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeResponseDTO;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeResumeDTO;
import tn.eprit.bahabouaicha4cce2.entity.Equipement;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "tarifJournalier", target = "tarif")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "tarif", target = "tarifJournalier")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "statut", ignore = true)
    Vehicule toEntity(VehiculeDTO vehiculeDTO);


    // Entity -> VehiculeResponseDTO
    @Mapping(source = "idVehicule", target = "id")
    @Mapping(source = "agence.nom", target = "nomAgence")
    @Mapping(source = "equipements", target = "equipements")
    VehiculeResponseDTO toDtoResponse(Vehicule vehicule);

    // Entity -> VehiculeResumeDTO
    @Mapping(source = "idVehicule", target = "id")
    VehiculeResumeDTO toResumeDto(Vehicule vehicule);
    List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

    // VehiculeRequestDTO -> Entity

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", constant = "DISPONIBLE")
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntityRequest(VehiculeRequestDTO dto);

    // Conversion d'un Equipement l String
    default String toLibelle(Equipement equipement) {
        return equipement != null ? equipement.getLibelle() : null;
    }
}