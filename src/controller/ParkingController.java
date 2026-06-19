package controller;

import exception.NoAvailableParkingSpotException;
import exception.ParkingLotNotFoundException;
import exception.ParkingNotAllowedForVehicleType;
import model.Bill;
import model.ParkingLot;
import model.Ticket;
import model.Vehicle;
import model.constants.VehicleType;
import repository.ParkingLotRepository;
import service.ParkingLotService;

public class ParkingController {
    private final ParkingLotService parkingLotService;
    private final ParkingLotRepository parkingLotRepo;

    public ParkingController(ParkingLotService parkingLotService, ParkingLotRepository parkingLotRepo) {
        this.parkingLotService = parkingLotService;
        this.parkingLotRepo = parkingLotRepo;
    }
    public Ticket getParkingLot(int parkingLotId, Vehicle vehicle) {
        if(vehicle.getVehicleType().equals(VehicleType.TWO_WHEELER)) {
            throw new ParkingNotAllowedForVehicleType("Parking not allowed");
        }
        ParkingLot lot = parkingLotRepo.get(parkingLotId);
        if(lot==null){
            throw new ParkingLotNotFoundException("Parking lot not found");
        }
        return parkingLotService.generateTicket(lot,vehicle);
    }

    public Bill generateBill(int parkingLotId, Ticket ticket) {
        ParkingLot lot = parkingLotRepo.get(parkingLotId);
        if(lot==null){
            throw new ParkingLotNotFoundException("Parking lot not found");
        }
        return parkingLotService.generateBill(ticket,lot);
    }
}
