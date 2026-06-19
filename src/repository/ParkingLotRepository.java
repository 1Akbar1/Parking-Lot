package repository;

import model.ParkingLot;

public interface ParkingLotRepository {
    ParkingLot get(int id);
    void put(ParkingLot parkingLot);
}
