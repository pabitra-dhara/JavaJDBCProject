package model;

public class Reservation {
    private String ticketNo;
    private Passenger passenger;
    private String flightNo;
    private int seatNo;

    public Reservation(String ticketNo, Passenger passenger, String flightNo, int seatNo) {
        this.ticketNo = ticketNo;
        this.passenger = passenger;
        this.flightNo = flightNo;
        this.seatNo = seatNo;
    }

    public String getTicketNo() { 
        return ticketNo; 
    }
    public Passenger getPassenger() { 
        return passenger; 
    }
    public String getFlightNo() { 
        return flightNo; 
    }
    public int getSeatNo() { 
        return seatNo; 
    }
}
