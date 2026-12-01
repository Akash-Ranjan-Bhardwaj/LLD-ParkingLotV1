package Models;

import java.util.List;

public class ParkingLot {
    private String name;
    private List<ParkingFloor> parkingfloors;

    public ParkingLot(String name, List<ParkingFloor> parkingfloors) {
        this.parkingfloors = parkingfloors;
        this.name = name;
    }

    //getters and setters

    public List<ParkingFloor> getParkingfloors() {
        return parkingfloors;
    }

    public void setParkingfloors(List<ParkingFloor> parkingfloors) {
        this.parkingfloors = parkingfloors;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
