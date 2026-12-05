package tn.eprit.bahabouaicha4cce2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.HashSet;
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

    @ManyToMany
    @JoinTable(name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id"))
    @Builder.Default
    Set<Equipement> equipements = new HashSet<>();

    @OneToMany(mappedBy = "vehicule")
    @JsonIgnore
    @Builder.Default
    Set<Reservation> reservations = new HashSet<>();

    @OneToMany(mappedBy = "vehicule")
    @JsonIgnore
    @Builder.Default
    Set<Maintenance> maintenances = new HashSet<>();
}