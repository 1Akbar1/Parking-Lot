package repository;

import model.ParkingFloor;
import model.ParkingLot;

public interface ParkingFloorRepository {
    ParkingFloor get(int id);
    void put(ParkingFloor parkingFloor);
}
