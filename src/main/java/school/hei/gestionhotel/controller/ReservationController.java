package school.hei.gestionhotel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import school.hei.gestionhotel.dao.ReservationDAO;
import school.hei.gestionhotel.entity.Reservation;

import java.time.LocalDate;
import java.util.List;

@RestController
public class ReservationController {

    private final ReservationDAO reservationDAO;

    public ReservationController(ReservationDAO reservationDAO) {
        this.reservationDAO = reservationDAO;
    }

    @GetMapping("/reservation")
    public List<Reservation> getReservations() {
        return reservationDAO.findAll();
    }

    @PostMapping("/reservation")
    public ResponseEntity<?> createReservation(@RequestBody Reservation request) {
        int roomNumber = request.getRoomNumber();
        LocalDate reservationDate = request.getReservationDate();

        if (roomNumber < 1 || roomNumber > 9) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: Invalid room number");
        }

        if (reservationDAO.existsByRoomAndDate(roomNumber, reservationDate)) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Error: Room " + roomNumber + " is already booked for date " + reservationDate);
        }

        Reservation newReservation = reservationDAO.save(request);
        return ResponseEntity.ok(reservationDAO.findAll());
    }
}