package tn.eprit.bahabouaicha4cce2.service.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.eprit.bahabouaicha4cce2.entity.Reservation;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule; // 👈 Zid hedha
import tn.eprit.bahabouaicha4cce2.repository.IReservationRepository;
import tn.eprit.bahabouaicha4cce2.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationService {

    private final IReservationRepository iReservationRepository;

    @Override
    public List<Reservation> getReservationsByEmail(String email) {
        return iReservationRepository.listReservationsByEmail(email);
    }

    @Override
    public List<Reservation> getReservationsByDate(LocalDate date) {
        return iReservationRepository.afficherReservationsParDate(date);
    }


    @Override
    public List<Vehicule> getVehiculesByClientEmail(String email) {
        return iReservationRepository.listerVehiculesReservesParEmail(email); // wala esm l'méthode li 7attit'ha fil repository
    }
}