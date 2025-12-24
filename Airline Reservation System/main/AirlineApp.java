package main;

import java.util.*;
import service.*;
import model.*;

public class AirlineApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ReservationService service = new ReservationService();

        while (true) {
            System.out.println("\n1. Display Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Generate Summary Report");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    service.displayFlights();
                    break;

                case 2:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Flight No: ");
                    String fno = sc.nextLine();

                    Reservation r = service.bookTicket(name, age, fno);
                    if (r != null)
                        System.out.println("Ticket Booked! Ticket No: " + r.getTicketNo());
                    break;

                case 3:
                    System.out.print("Enter Ticket No: ");
                    String ticket = sc.nextLine();
                    if (service.cancelTicket(ticket))
                        System.out.println("Ticket Cancelled.");
                    else
                        System.out.println("Invalid Ticket.");
                    break;

                case 4:
                    service.generateReport();
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
