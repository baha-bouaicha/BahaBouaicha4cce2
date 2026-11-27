package tn.eprit.bahabouaicha4cce2.Web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.eprit.bahabouaicha4cce2.Web.dto.VehiculeDTO;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    // 1. Conversion mel Entity l DTO (toDto)
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "tarifJournalier", target = "tarif")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDto(Vehicule vehicule);
}