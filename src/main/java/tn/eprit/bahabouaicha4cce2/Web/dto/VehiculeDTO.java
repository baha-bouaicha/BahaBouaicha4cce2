package tn.eprit.bahabouaicha4cce2.Web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    @NotNull(message = "Le champ Immatriculation est obligatoire")
    private String immatriculation;

    @NotBlank(message = "Le champ Marque ne doit pas etre vide")
    private String marque;

    private String modele;

    @NotNull(message = "Le champ Tarif est obligatoire")
    @Positive(message = "Le champ Tarif doit etre positif")
    private BigDecimal tarif;

    private String nomAgence;
}