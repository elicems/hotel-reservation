package aplication;

import model.entities.Reservation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Room number: ");
        int num = t.nextInt();
        t.nextLine();
        System.out.print("Check-in date: ");
        String dateCIN = t.nextLine();
        LocalDate checkIn = LocalDate.parse(dateCIN, dtf);
        System.out.print("Check-out date: ");
        String dateCOUT = t.nextLine();
        LocalDate checkOut = LocalDate.parse(dateCOUT, dtf);

        if (!checkOut.isAfter(checkIn)) {
            System.out.println("Error in reservation: check-out must be after check-in");
        } else {
            Reservation reservation = new Reservation(num, checkIn, checkOut);
            System.out.println(reservation);

            System.out.println();
            System.out.println("Enter data to update the reservation: ");
            System.out.print("Check-in date: ");
            dateCIN = t.nextLine();
            checkIn = LocalDate.parse(dateCIN, dtf);
            System.out.print("Check-out date: ");
            dateCOUT = t.nextLine();
            checkOut = LocalDate.parse(dateCOUT, dtf);

            LocalDate now = LocalDate.now();
            if (checkIn.isBefore(now) || checkOut.isBefore(now)) {
                System.out.println("Error in reservation: Reservation dates for updates must be future dates");
            } else if (!checkOut.isAfter(checkIn)) {
                System.out.println("Error in reservation: check-out must be after check-in");
            } else {
                reservation.updateDates(checkIn, checkOut);
                System.out.println(reservation);
            }
            t.close();
        }
    }
}
