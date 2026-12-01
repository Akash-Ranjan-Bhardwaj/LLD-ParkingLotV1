package service;

import CostCalStrategy.CostCalStrategy;
import Models.ParkingFloor;
import Models.ParkingSpot;
import ParkingStrategy.ParkingStrategy;
import PaymentStrategy.PaymentStrategy;
import drivables.Ticket;
import drivables.Vehicle;

import java.time.LocalDateTime;
import java.util.List;

public class ParkingManger {
    private List<ParkingFloor> parkingFloors;
    private ParkingStrategy parkingStrategy;
    private PaymentStrategy paymentStrategy;
    private CostCalStrategy costCalStrategy;

    public ParkingManger(List<ParkingFloor> parkingFloors, ParkingStrategy parkingStrategy, PaymentStrategy paymentStrategy, CostCalStrategy costCalStrategy) {
        this.parkingFloors = parkingFloors;
        this.parkingStrategy = parkingStrategy;
        this.paymentStrategy = paymentStrategy;
        this.costCalStrategy = costCalStrategy;
    }



    public void parkVehicle(Vehicle vehicle){
        //call parkingstrategy.findsplot and get spot
        ParkingSpot parkingSpot= parkingStrategy.findSpot(vehicle, parkingFloors);
        //assign the spot->vehicle populate: vehicle:parkingSpot and parkingSpot:vehicle and ticket:vehicle vehicle:ticket
        // generate ticket and return
        parkingSpot.setVehicle(vehicle);
        vehicle.setParkingSpot(parkingSpot);

        Ticket ticketIssued= new Ticket(vehicle, LocalDateTime.now());
        ticketIssued.setVehicle(vehicle);
        ticketIssued.setEntryTime(LocalDateTime.now());

        vehicle.setTicket(ticketIssued);
        System.out.println("vehicle parked successfully "+ vehicle.getRegNo()+" ticket issued "+ ticketIssued.getTicketId()+" entry at "+ticketIssued.getEntryTime()  );
        return;

    }
    public void unparkVehicle(Vehicle vehicle){
        //free the spot
        vehicle.getParkingSpot().setOccupied(false);
        vehicle.setParkingSpot(null);

        //calculte price
        double price= costCalStrategy.calCost(vehicle);
        
        System.out.println("unpaked successfullll----------");
        System.out.println("bill generated of  "+ price );
        //generate cost of ticket
        paymentStrategy.pay();
        //make it do the payment
        return;
        //return
    }

}
