package school.hei.gestionhotel.dao.impl;

import school.hei.gestionhotel.config.DBConnection;
import school.hei.gestionhotel.dao.ReservationDAO;
import school.hei.gestionhotel.entity.Reservation;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAOImpl implements ReservationDAO {

    private final DBConnection dbConnection;

    public ReservationDAOImpl() {
        this.dbConnection = new DBConnection();
    }

    @Override
    public Reservation save(Reservation reservation) {
        String sql = """
            insert into reservations (client_name, client_phone_number, client_email, room_number, room_description, reservation_date)
            values (?, ?, ?, ?, ?, ?)
            returning id, client_name, client_phone_number, client_email, room_number, room_description, reservation_date
            """;

        Connection conn = null;
        try {
            conn = dbConnection.getDBConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, reservation.getClientName());
            ps.setString(2, reservation.getClientPhoneNumber());
            ps.setString(3, reservation.getClientEmail());
            ps.setInt(4, reservation.getRoomNumber());
            ps.setString(5, reservation.getRoomDescription());
            ps.setDate(6, Date.valueOf(reservation.getReservationDate()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRowToReservation(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save reservation", e);
        } finally {
            dbConnection.close(conn);
        }

        throw new RuntimeException("Failed to save reservation - no result returned");
    }

    @Override
    public List<Reservation> findAll() {
        List<Reservation> reservations = new ArrayList<>();
        String sql = """
                     select (id, client_name, client_phone_number, client_email, room_number, room_description, reservation_date)
                     from reservations order by created_at desc ;
                     """;

        Connection conn = null;
        try {
            conn = dbConnection.getDBConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                reservations.add(mapRowToReservation(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve reservations", e);
        } finally {
            dbConnection.close(conn);
        }

        return reservations;
    }

    @Override
    public boolean existsByRoomAndDate(int roomNumber, LocalDate reservationDate) {
        String sql = "select count(id) from reservations where room_number = ? and reservation_date = ?";

        Connection conn = null;
        try {
            conn = dbConnection.getDBConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, roomNumber);
            ps.setDate(2, Date.valueOf(reservationDate));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to check reservation existence", e);
        } finally {
            dbConnection.close(conn);
        }

        return false;
    }

    private Reservation mapRowToReservation(ResultSet rs) throws SQLException {
        return new Reservation(
            rs.getString("client_name"),
            rs.getString("client_phone_number"),
            rs.getString("client_email"),
            rs.getInt("room_number"),
            rs.getString("room_description"),
            rs.getDate("reservation_date").toLocalDate()
        );
    }
}
