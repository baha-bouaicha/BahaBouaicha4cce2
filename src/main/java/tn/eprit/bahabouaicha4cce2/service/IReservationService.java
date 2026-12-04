package tn.eprit.bahabouaicha4cce2.service;

import tn.eprit.bahabouaicha4cce2.entity.Reservation;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule; // 👈 Zid hedha
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    List<Reservation> getReservationsByEmail(String email);
    List<Reservation> getReservationsByDate(LocalDate date);


    List<Vehicule> getVehiculesByClientEmail(String email);
}