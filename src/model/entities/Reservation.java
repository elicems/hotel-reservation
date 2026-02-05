package model.entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Reservation {
    private Integer roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Reservation(){
    }

    public Reservation(Integer roomNumber, LocalDate checkIn, LocalDate checkOut) {
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }
    public Integer duration(){
        return checkOut.getDayOfMonth() - checkIn.getDayOfMonth();
    }
    public String updateDates(LocalDate checkIn,LocalDate checkOut) {
        LocalDate now = LocalDate.now();
        if (checkIn.isBefore(now) || checkOut.isBefore(now)) {
            return "Reservation dates for updates must be future dates";
        }
        if (!checkOut.isAfter(checkIn)) {
            return "Check-out must be after check-in";
        }
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        return null;
    }

    @Override
    public String toString() {
        return "Reservation: " +
                "Room " +
                getRoomNumber() +
                ", " +
                "Check-in: " +
                getCheckIn().format(dtf) +
                ", " + "Check-out: " +
                getCheckOut().format(dtf) + ", " +
                duration() + " nights";

    }
}
