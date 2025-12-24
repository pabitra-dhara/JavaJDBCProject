package model;

public class Flight {
    private String flightNo;
    private String source;
    private String destination;
    private int totalSeats;
    private int seatsAvailable;

    public Flight(String flightNo, String source, String destination, int totalSeats, int seatsAvailable) {
        this.flightNo = flightNo;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.seatsAvailable = seatsAvailable;
    }

    public String getFlightNo() { 
        return flightNo; 
    }
    public String getSource() { 
        return source; 
    }
    public String getDestination() { 
        return destination; 
    }
    public int getTotalSeats() { 
        return totalSeats; 
    }
    public int getSeatsAvailable() { 
        return seatsAvailable; 
    }

    // Update seat availability
    // public boolean bookSeat() {
    //     if(seatsAvailable > 0) {
    //         seatsAvailable--;
    //         return true;
    //     }
    //     return false;
    // }

    // public void cancelSeat() {
    //     if(seatsAvailable < totalSeats)
    //         seatsAvailable++;
    // }

    @Override
    public String toString() {
        return flightNo + " | " + source + " -> " + destination +" | Available: " + seatsAvailable + "/" + totalSeats;
    }
}
