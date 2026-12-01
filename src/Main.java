import CostCalStrategy.simpleCostCalStrategy;
import Models.ParkingFloor;
import Models.ParkingLot;
import Models.ParkingSpot;
import ParkingStrategy.NearestAvailableStrategy;
import PaymentStrategy.UpiStrategy;
import drivables.Vehicle;
import drivables.Vehicletype;
import service.ParkingManger;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        ParkingFloor parkingFloor1= new ParkingFloor();
        ParkingFloor parkingFloor2= new ParkingFloor();
        ParkingFloor parkingFloor3= new ParkingFloor();
        ParkingLot parkingLot1= new ParkingLot("CompanyXYZ",new ArrayList<>(List.of(parkingFloor1,parkingFloor2,parkingFloor3)));

        ParkingSpot parkingSpot1= new ParkingSpot();
        ParkingSpot parkingSpot2= new ParkingSpot();
        ParkingSpot parkingSpot3= new ParkingSpot();
        ParkingSpot parkingSpot4= new ParkingSpot();
        ParkingSpot parkingSpot5= new ParkingSpot();

        parkingFloor1.setParkingSpots(List.of(parkingSpot1,parkingSpot2));
        parkingFloor2.setParkingSpots(List.of(parkingSpot3,parkingSpot4));
        parkingFloor3.setParkingSpots(List.of(parkingSpot5));

        ParkingManger parkingManger= new ParkingManger(List.of(parkingFloor1,parkingFloor2,parkingFloor3), new NearestAvailableStrategy(), new UpiStrategy(),new simpleCostCalStrategy());

        //creating vehicle and parking it too;
        Vehicle vehicle1= new Vehicle(23, "Red",Vehicletype.CAR);
        parkingManger.parkVehicle(vehicle1);

        //creating vehicle and parking it too;
        Vehicle vehicle2= new Vehicle(34, "Black",Vehicletype.BIKE);
        parkingManger.parkVehicle(vehicle2);
        parkingManger.unparkVehicle(vehicle2);

        parkingManger.unparkVehicle(vehicle1);

    }

}
