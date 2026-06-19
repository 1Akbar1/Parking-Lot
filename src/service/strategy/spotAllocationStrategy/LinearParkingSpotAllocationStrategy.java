package service.strategy.spotAllocationStrategy;

import exception.NoAvailableParkingSpotException;
import model.ParkingFloor;
import model.ParkingLot;
import model.ParkingSpot;
import model.Vehicle;
import model.constants.ParkingSpotStatus;
import model.constants.ParkingSpotType;

public class LinearParkingSpotAllocationStrategy implements SpotAllocationStrategy {
    @Override
    public ParkingSpot allocateSpot(ParkingLot parkingLot, Vehicle vehicle) {
        for(ParkingFloor floor: parkingLot.getParkingFloors()){
            for(ParkingSpot spot: floor.getParkingSpots()){
                if(spot.getParkingSpotStatus().equals(ParkingSpotStatus.EMPTY) && spot.getVehicleType().equals(vehicle.getVehicleType())){
                    return spot;
                }
            }
        }
        throw new NoAvailableParkingSpotException("Parking lot is full");
    }
}
