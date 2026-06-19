package repository;

import model.ParkingLot;
import model.ParkingSpot;

public interface ParkingSpotRepository {
    ParkingSpot get(int id);
    void put(ParkingSpot parkingSpot);
}
