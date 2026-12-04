package tn.eprit.bahabouaicha4cce2.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List; // 👈 Zid hedha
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
    @JoinColumn(name = "agence_id")
    Agence agence;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id"))
    @Builder.Default
    Set<Equipement> equipements = new HashSet<>();

    // 👇 Zidna l'relation hedhi (bech l'requête mte3ek tekhdem)
    @OneToMany(mappedBy = "vehicule")
    List<Reservation> reservations;
}