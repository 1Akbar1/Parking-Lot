package service;

import model.*;
import model.constants.BillStatus;
import model.constants.ParkingSpotStatus;
import repository.ParkingFloorRepository;
import repository.ParkingLotRepository;
import repository.ParkingSpotRepository;
import service.strategy.billGenerationStrategy.BillCalculationStrategy;
import service.strategy.billGenerationStrategy.BillCalculationStrategyFactory;
import service.strategy.billGenerationStrategy.PricingStrategy;
import service.strategy.spotAllocationStrategy.AllocationStrategy;
import service.strategy.spotAllocationStrategy.SpotAllocationStrategy;
import service.strategy.spotAllocationStrategy.SpotAllocationStrategyFactory;

import java.time.LocalDateTime;

public class ParkingLotService {
    private final ParkingFloorRepository parkingFloorRepo;

    public ParkingLotService(ParkingFloorRepository parkingFloorRepo) {
        this.parkingFloorRepo = parkingFloorRepo;
    }

    public Ticket generateTicket(ParkingLot parkingLot, Vehicle vehicle){
        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        SpotAllocationStrategy strategy = SpotAllocationStrategyFactory.createSpotAllocationStrategy(AllocationStrategy.LINEAR);
        ParkingSpot spot = strategy.allocateSpot(parkingLot,vehicle);
        ticket.setParkingSpot(spot);
        spot.setParkingSpotStatus(ParkingSpotStatus.OCCUPIED);
        ParkingFloor floor = parkingFloorRepo.get(spot.getFloorNumber());
        ticket.setEntryGate(floor.getEntryGate());
        ticket.setEntryTime(LocalDateTime.now());
        parkingLot.setOccupiedSlots(parkingLot.getOccupiedSlots()+1);
        return ticket;
    }

    public Bill generateBill(Ticket ticket,ParkingLot parkingLot){
        Bill bill = new Bill();
        bill.setId(ticket.getParkingSpot().getId()+1234);
        bill.setTicket(ticket);
        bill.setBillStatus(BillStatus.UNPAID);
        BillCalculationStrategy strategy=BillCalculationStrategyFactory.getBillCalculationStrategy(PricingStrategy.LINEAR);
        bill.setAmount(strategy.calculateBill(parkingLot,ticket));
        ParkingFloor floor = parkingFloorRepo.get(ticket.getParkingSpot().getFloorNumber());
        bill.setExitGate(floor.getExitGate());
        bill.setExitTime(LocalDateTime.now());
        return bill;
    }
}
