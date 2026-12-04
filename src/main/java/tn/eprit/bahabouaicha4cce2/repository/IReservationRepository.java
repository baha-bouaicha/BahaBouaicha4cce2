package tn.eprit.bahabouaicha4cce2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.eprit.bahabouaicha4cce2.entity.Reservation;
import tn.eprit.bahabouaicha4cce2.entity.Vehicule; //

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT res FROM Reservation res WHERE res.client.email = :email")
    List<Reservation> listReservationsByEmail(@Param("email") String email);

    @Query("SELECT res FROM Reservation res WHERE res.dateDebut = :d")
    List<Reservation> afficherReservationsParDate(@Param("d") LocalDate d);

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r WHERE r.client.email = :email")
    List<Vehicule> listerVehiculesReservesParEmail(@Param("email") String email);
}