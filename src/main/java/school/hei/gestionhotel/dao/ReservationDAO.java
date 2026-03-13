package school.hei.gestionhotel.dao;

import school.hei.gestionhotel.entity.Reservation;

import java.util.List;

public class ReservationDAO {
    Reservation save(Reservation reservation);
    List<Reservation> findAll();
    boolean existsByRoomAndDate(int roomNumber, java.time.LocalDate reservationDate);
}
