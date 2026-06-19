package service.strategy.billGenerationStrategy;

import model.ParkingLot;
import model.Ticket;
import service.strategy.spotAllocationStrategy.AllocationStrategy;

public interface BillCalculationStrategy {
    double calculateBill(ParkingLot  parkingLot, Ticket ticket);
}
