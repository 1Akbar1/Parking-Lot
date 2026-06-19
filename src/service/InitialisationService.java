package service;

import model.Gate;
import model.ParkingFloor;
import model.ParkingLot;
import model.ParkingSpot;
import model.constants.GateType;
import model.constants.ParkingSpotStatus;
import model.constants.VehicleType;
import repository.GateRepository;
import repository.ParkingFloorRepository;
import repository.ParkingLotRepository;
import repository.ParkingSpotRepository;

import java.util.ArrayList;
import java.util.List;

public class InitialisationService {
    private final GateRepository gateRepository;
    private final ParkingFloorRepository parkingFloorRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final ParkingSpotRepository parkingSpotRepository;

    public InitialisationService(GateRepository gateRepository, ParkingFloorRepository parkingFloorRepository, ParkingLotRepository parkingLotRepository, ParkingSpotRepository parkingSpotRepository) {
        this.gateRepository = gateRepository;
        this.parkingFloorRepository = parkingFloorRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.parkingSpotRepository = parkingSpotRepository;
    }
    public ParkingLot init(){
        System.out.println("Initialising Parking Lot");
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.setName("Parking Lot");
        parkingLot.setAddress("Noida");
        parkingLot.setCapacity(100);
        parkingLot.setVehicleTypes(List.of(VehicleType.FOUR_WHEELER,VehicleType.TWO_WHEELER));

        List<ParkingFloor> parkingFloors = new ArrayList<>();
        for(int i=0;i<10;i++) {
            ParkingFloor parkingFloor = new ParkingFloor();
            parkingFloor.setFloorNumber(i);
            List<ParkingSpot> spots = new ArrayList<>();
            for (int j = 0; j < 10; j++) {
                ParkingSpot parkingSpot = new ParkingSpot();
                parkingSpot.setNumber((i * 100) + j);
                parkingSpot.setParkingSpotStatus(ParkingSpotStatus.EMPTY);
                parkingSpot.setVehicleType(VehicleType.FOUR_WHEELER);
                parkingSpot.setFloorNumber(parkingFloor.getFloorNumber());
                spots.add(parkingSpot);
                parkingSpotRepository.put(parkingSpot);
            }
            parkingFloor.setParkingSpots(spots);
            Gate entryGate = new Gate();
            entryGate.setGateNumber(i * 100 + 1);
            entryGate.setGateType(GateType.ENTRY_GATE);
            entryGate.setOperatorName("Operator : " + i + 1);
            parkingFloor.setEntryGate(entryGate);
            gateRepository.put(entryGate);

            Gate exitGate = new Gate();
            exitGate.setId((i * 1000) + 2);
            exitGate.setGateNumber(i * 100 + 2);
            exitGate.setGateType(GateType.EXIT_GATE);
            exitGate.setOperatorName("Operator : " + i + 2);
            parkingFloor.setExitGate(exitGate);
            gateRepository.put(exitGate);
            parkingFloors.add(parkingFloor);
            parkingFloorRepository.put(parkingFloor);
        }
        parkingLot.setParkingFloors(parkingFloors);
        parkingLotRepository.put(parkingLot);
        return parkingLotRepository.get(1);
    }
}
