package drivables;

import java.time.LocalDateTime;

public class Ticket {
    private static int currNo=0;
    int ticketId;
    Vehicle vehicle;
    double cost;
    LocalDateTime entryTime;
    LocalDateTime exitTime;

    public int getTicketId() {
        return ticketId;
    }

    public Ticket(Vehicle vehicle, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.entryTime = entryTime;
        this.ticketId = currNo++;
    }


    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }
}
