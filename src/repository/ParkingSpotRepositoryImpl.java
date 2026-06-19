package repository;

import exception.ParkingLotNotFoundException;
import model.ParkingLot;
import model.ParkingSpot;

import java.util.HashMap;
import java.util.Map;

public class ParkingSpotRepositoryImpl implements ParkingSpotRepository {
    Map<Integer, ParkingSpot> parkingSpots;
    private static int idCounter = 1;

    public ParkingSpotRepositoryImpl() {
        parkingSpots = new HashMap<>();
    }

    @Override
    public ParkingSpot get(int id) {
        ParkingSpot parkingSpot = parkingSpots.get(id);
        if (parkingSpots == null) {
            throw new ParkingLotNotFoundException("Parking Spot does not exist");
        }
        return parkingSpot;
    }

    @Override
    public void put(ParkingSpot parkingSpot) {
        parkingSpot.setId(idCounter++);
        parkingSpots.put(parkingSpot.getId(), parkingSpot);
        System.out.println("Parking Spot has been added successfully");
    }
}
