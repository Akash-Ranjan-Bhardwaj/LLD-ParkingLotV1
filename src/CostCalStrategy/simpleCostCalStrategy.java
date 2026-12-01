package CostCalStrategy;

import drivables.Vehicle;
import drivables.Vehicletype;

public class simpleCostCalStrategy implements CostCalStrategy {
    @Override
    public double calCost(Vehicle vehicle) {
        if(vehicle.getVehicletype()== Vehicletype.CAR){
            return 100;
        }
        if(vehicle.getVehicletype()== Vehicletype.BIKE){
            return 50;
        }
        if(vehicle.getVehicletype()== Vehicletype.ELECTRIC_BIKE){
            return 150;
        }
        if(vehicle.getVehicletype()== Vehicletype.ELECTRIC_CAR){
            return 200;
        }

        return 0;
    }
}
