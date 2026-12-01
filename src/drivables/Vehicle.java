package drivables;

import Models.ParkingSpot;

public class Vehicle {
    private int regNo;
    private String color;
    private Vehicletype vehicletype;

    private ParkingSpot parkingSpot;
    private Ticket ticket;

    public Vehicle(int regNo, String color, Vehicletype vehicletype) {
        this.regNo = regNo;
        this.color = color;
        this.vehicletype = vehicletype;
    }

    public int getRegNo() {
        return regNo;
    }

    public void setRegNo(int regNo) {
        this.regNo = regNo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Vehicletype getVehicletype() {
        return vehicletype;
    }

    public void setVehicletype(Vehicletype vehicletype) {
        this.vehicletype = vehicletype;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}
