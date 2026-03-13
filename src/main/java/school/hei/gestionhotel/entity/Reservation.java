package school.hei.gestionhotel.entity;

import java.time.LocalDate;
import java.util.Objects;

public class Reservation {
    private final String clientName;
    private final String clientPhoneNumber;
    private final String clientEmail;
    private final int roomNumber;
    private final String roomDescription;
    private final LocalDate reservationDate;

    public Reservation(String clientName, String clientPhoneNumber, String clientEmail, int roomNumber, String roomDescription, LocalDate reservationDate) {
        this.clientName = clientName;
        this.clientPhoneNumber = clientPhoneNumber;
        this.clientEmail = clientEmail;
        this.roomNumber = roomNumber;
        this.roomDescription = roomDescription;
        this.reservationDate = reservationDate;
    }

    public String getClientName() {
        return clientName;
    }

    public String getClientPhoneNumber() {
        return clientPhoneNumber;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "clientName='" + clientName + '\'' +
                ", clientPhoneNumber='" + clientPhoneNumber + '\'' +
                ", clientEmail='" + clientEmail + '\'' +
                ", roomNumber=" + roomNumber +
                ", roomDescription='" + roomDescription + '\'' +
                ", reservationDate=" + reservationDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return roomNumber == that.roomNumber && Objects.equals(clientName, that.clientName) && Objects.equals(clientPhoneNumber, that.clientPhoneNumber) && Objects.equals(clientEmail, that.clientEmail) && Objects.equals(roomDescription, that.roomDescription) && Objects.equals(reservationDate, that.reservationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientName, clientPhoneNumber, clientEmail, roomNumber, roomDescription, reservationDate);
    }
}