package ParkingStrategy;

import Models.ParkingFloor;
import Models.ParkingSpot;
import drivables.Vehicle;

import java.util.List;

public interface ParkingStrategy {

    ParkingSpot findSpot(Vehicle vehicle, List<ParkingFloor> parkingFloors);

}
