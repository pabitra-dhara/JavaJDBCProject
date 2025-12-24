package service;

import model.*;
import java.sql.*;
import java.util.*;

public class ReservationService {

    // Display Flights
    public void displayFlights() {
        String sql = "SELECT * FROM flights";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- Available Flights ---");
            while (rs.next()) {
                System.out.println(
                        rs.getString("flight_no") + " | " +
                        rs.getString("source") + " -> " +
                        rs.getString("destination") + " | Available: " +
                        rs.getInt("seats_available") + "/" +
                        rs.getInt("total_seats")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Book Ticket
    public Reservation bookTicket(String name, int age, String flightNo) {

        try (Connection con = DBConnection.getConnection()) {

            String checkSql = "SELECT seats_available, total_seats FROM flights WHERE flight_no=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setString(1, flightNo);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next() || rs.getInt("seats_available") == 0) {
                System.out.println("No seats available!");
                return null;
            }

            int seatNo = rs.getInt("total_seats") - rs.getInt("seats_available") + 1;
            String ticketNo = "T" + System.currentTimeMillis();


            String insertRes = "INSERT INTO reservations VALUES(?,?,?,?,?)";
            PreparedStatement ps2 = con.prepareStatement(insertRes);
            ps2.setString(1, ticketNo);
            ps2.setString(2, name);
            ps2.setInt(3, age);
            ps2.setString(4, flightNo);
            ps2.setInt(5, seatNo);
            ps2.executeUpdate();


            String updateSeat = "UPDATE flights SET seats_available=seats_available-1 WHERE flight_no=?";
            PreparedStatement ps3 = con.prepareStatement(updateSeat);
            ps3.setString(1, flightNo);
            ps3.executeUpdate();

            return new Reservation(ticketNo, new Passenger(name, age), flightNo, seatNo);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Cancel Ticket
    public boolean cancelTicket(String ticketNo) {

        try (Connection con = DBConnection.getConnection()) {


            PreparedStatement ps1 = con.prepareStatement("SELECT flight_no FROM reservations WHERE ticket_no=?");
            ps1.setString(1, ticketNo);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) return false;
            String flightNo = rs.getString(1);


            PreparedStatement ps2 = con.prepareStatement("DELETE FROM reservations WHERE ticket_no=?");
            ps2.setString(1, ticketNo);
            ps2.executeUpdate();

            // restore seat
            PreparedStatement ps3 = con.prepareStatement("UPDATE flights SET seats_available=seats_available+1 WHERE flight_no=?");
            ps3.setString(1, flightNo);
            ps3.executeUpdate();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Reservation> getReservations() {

        List<Reservation> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM reservations")) {

            while (rs.next()) {
                list.add(new Reservation(
                        rs.getString("ticket_no"),
                        new Passenger(rs.getString("passenger_name"), rs.getInt("age")),
                        rs.getString("flight_no"),
                        rs.getInt("seat_no")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void generateReport() {
    String sql = "SELECT * FROM reservations";

    try (
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql)
    ) {
        System.out.println("\n--- Reservation Summary ---");
        while (rs.next()) {
            System.out.println(
                rs.getString("ticket_no") + " | " +
                rs.getString("passenger_name") + " | " +
                rs.getString("flight_no") + " | Seat: " +
                rs.getInt("seat_no")
            );
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
