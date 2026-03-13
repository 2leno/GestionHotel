package school.hei.gestionhotel.controller;

import school.hei.gestionhotel.entity.Reservation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

public class ReservationController {
    List<Integer> availableRooms = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
    List<Reservation> reservations = new ArrayList<>();

    @GetMapping("/reservation")
    List<Reservation> getReservations() {
        return reservations;
    }

    @PostMapping("/reservation")
    ResponseEntity<?> saveReservation(@RequestBody Reservation reservation) {
        Boolean reservationCheched = reservations
                .stream()
                .filter(reservations -> reservations.getRoomNumber() == reservation.getRoomNumber())
                .map(Reservation::getReservationDate)
                .anyMatch(localDate -> localDate.equals(reservation.getReservationDate()));
        if (reservationCheched) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("The room is already booked for this day!");
        }
        if (!availableRooms.contains(reservation.getRoomNumber())) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid room number. The hotel has rooms from 1 to 9");
        }
        reservations.add(reservation);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reservation);
    }
}
