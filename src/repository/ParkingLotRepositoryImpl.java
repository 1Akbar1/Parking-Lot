package repository;

import exception.ParkingLotNotFoundException;
import model.ParkingLot;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotRepositoryImpl implements ParkingLotRepository {
    Map<Integer,ParkingLot> parkingLots;
    private static int idCounter = 1;

    public ParkingLotRepositoryImpl() {
        parkingLots = new HashMap<>();
    }

    @Override
    public ParkingLot get(int id) {
        ParkingLot parkingLot = parkingLots.get(id);
        if (parkingLot == null) {
            throw new ParkingLotNotFoundException("Parking Lot does not exist");
        }
        return parkingLot;
    }

    @Override
    public void put(ParkingLot parkingLot) {
        parkingLot.setId(idCounter++);
        parkingLots.put(parkingLot.getId(), parkingLot);
        System.out.println("Parking lot has been added successfully");
    }
}
