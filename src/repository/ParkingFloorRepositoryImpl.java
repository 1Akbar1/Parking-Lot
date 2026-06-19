package repository;

import exception.ParkingLotNotFoundException;
import model.ParkingFloor;
import model.ParkingLot;
import model.ParkingSpot;
import model.constants.ParkingSpotStatus;

import java.util.HashMap;
import java.util.Map;

public class ParkingFloorRepositoryImpl implements ParkingFloorRepository {
    Map<Integer,ParkingFloor> parkingFloorMap;
    private static int idCounter = 1;

    public ParkingFloorRepositoryImpl() {
        parkingFloorMap = new HashMap<>();
    }

    @Override
    public ParkingFloor get(int id) {
        ParkingFloor parkingFloor = parkingFloorMap.get(id);
        if (parkingFloor == null) {
            throw new ParkingLotNotFoundException("Floor does not exist");
        }
        return parkingFloor;
    }

    @Override
    public void put(ParkingFloor parkingFloor) {
        if(parkingFloor.getId()==0) {
            parkingFloor.setId(idCounter++);
        }
        ParkingSpot spot = parkingFloor.getParkingSpots().stream().filter(parkingSpot ->
                parkingSpot.getParkingSpotStatus().equals(ParkingSpotStatus.EMPTY)).findFirst().orElse(null);
        if (spot == null) {
            parkingFloor.setFull(true);
        }
        parkingFloorMap.put(parkingFloor.getId(), parkingFloor);
        System.out.println("Floor added successfully");
    }
}
