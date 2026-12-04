package tn.eprit.bahabouaicha4cce2.Web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.eprit.bahabouaicha4cce2.entity.Reservation;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule; // 👈 Zidna hedha (dharouri)
import tn.eprit.bahabouaicha4cce2.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "ReservationBaha", description = "Gestion des réservations")
public class ReservationController {

    private final IReservationService iReservationService;

    @Operation(summary = "Lister les réservations par email client")
    @GetMapping("/email")
    public List<Reservation> getByEmail(@RequestParam String email) {
        return iReservationService.getReservationsByEmail(email);
    }

    @Operation(summary = "Afficher les réservations par date de début")
    @GetMapping("/date")
    public List<Reservation> getByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate d) {
        return iReservationService.getReservationsByDate(d);
    }


    @Operation(summary = "Lister les véhicules réservés par un client (email)")
    @GetMapping("/vehicules-reserves")
    public List<Vehicule> getVehiculesReservesByEmail(@RequestParam String email) {
        return iReservationService.getVehiculesByClientEmail(email);
    }
}