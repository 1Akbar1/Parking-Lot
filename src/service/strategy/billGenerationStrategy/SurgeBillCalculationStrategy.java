package service.strategy.billGenerationStrategy;

import model.ParkingLot;
import model.Ticket;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class SurgeBillCalculationStrategy implements BillCalculationStrategy{
    @Override
    public double calculateBill(ParkingLot parkingLot, Ticket ticket) {
        double L1_SURGE = 1.2;
        double L2_SURGE = 1.65;
        double amount = calculateLinear(ticket);
        int surgeFactor = parkingLot.getOccupiedSlots()/parkingLot.getCapacity();
        if(surgeFactor>=0.5 && surgeFactor<0.75) amount *= L1_SURGE;
        if(surgeFactor>=0.75)  amount *= L2_SURGE;

        return amount;
    }

    private static double calculateLinear(Ticket ticket) {
        double BASIC_RATE = 50;
        double HOURLY_RATE = 40;
        LocalDateTime entryTime = ticket.getEntryTime();
        LocalDateTime exitTime = LocalDateTime.now();

        long seconds = ChronoUnit.SECONDS.between(entryTime, exitTime);
        double amount = BASIC_RATE;
        seconds-=3600;
        while(seconds>0){
            amount+=HOURLY_RATE;
            seconds-=3600;
        }
        return amount;
    }
}
