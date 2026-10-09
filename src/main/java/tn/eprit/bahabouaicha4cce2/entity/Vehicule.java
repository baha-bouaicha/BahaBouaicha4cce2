package tn.eprit.bahabouaicha4cce2.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;

    String immatriculation;
    String marque;
    String modele;

    @Enumerated(EnumType.STRING)
    CategorieVehicule categorie;

    BigDecimal tarifJournalier;

    @Enumerated(EnumType.STRING)
    StatutVehicule statut;

    @ManyToOne

    Agence agence;

    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.ALL)

    Set<Maintenance> maintenances ;

    @ManyToMany

    Set<Equipement> equipements;

    @OneToMany(mappedBy = "vehicule")
    Set<Reservation> reservations ;
}