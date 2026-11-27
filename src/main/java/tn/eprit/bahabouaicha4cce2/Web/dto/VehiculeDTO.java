package tn.eprit.bahabouaicha4cce2.Web.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter

public class VehiculeDTO {
     private String immatriculation;
     private String marque;
     private String modele;
    private BigDecimal tarif;
    private String nomAgence;


}
