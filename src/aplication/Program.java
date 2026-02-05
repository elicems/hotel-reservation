package aplication;

import exceptions.DomainException;
import model.entities.Reservation;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            System.out.print("Room number: ");
            int num = t.nextInt();
            t.nextLine();
            System.out.print("Check-in date: ");
            String dateCIN = t.nextLine();
            LocalDate checkIn = LocalDate.parse(dateCIN, dtf);
            System.out.print("Check-out date: ");
            String dateCOUT = t.nextLine();
            LocalDate checkOut = LocalDate.parse(dateCOUT, dtf);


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
            reservation.updateDates(checkIn,checkOut);
            System.out.println(reservation);

        } catch (DateTimeParseException e) {
            System.out.println("Date format invalid");
        }
        catch (DomainException e){
            System.out.println("Error in reservation: " + e.getMessage());
        }
        catch (RuntimeException e){
            System.out.println("Unexpected error");
        }
        t.close();
        }
    }
