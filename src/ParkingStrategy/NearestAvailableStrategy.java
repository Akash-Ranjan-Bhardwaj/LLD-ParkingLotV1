package ParkingStrategy;

import Models.ParkingFloor;
import Models.ParkingSpot;
import drivables.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class NearestAvailableStrategy implements ParkingStrategy {
    @Override
    public ParkingSpot findSpot(Vehicle vehicle,  List<ParkingFloor> parkingFloors) {
        //loop through the parking floor and find the nearest spot available and return
        List<ParkingFloor> sortedFloors = new ArrayList<>(parkingFloors);

        Collections.sort(sortedFloors, new Comparator<ParkingFloor>() {
            @Override
            public int compare(ParkingFloor pf1, ParkingFloor pf2) {
                return Integer.compare(
                        pf1.getFloorNumber(),
                        pf2.getFloorNumber()
                );
            }
        });

        for(ParkingFloor pf : parkingFloors){
            for(ParkingSpot sp : pf.getParkingSpots()){
                if(!sp.isOccupied()){
                    return sp;
                }
            }
        }


        return null;
    }
}
