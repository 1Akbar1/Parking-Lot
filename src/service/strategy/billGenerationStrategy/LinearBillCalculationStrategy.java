package service.strategy.billGenerationStrategy;

import model.ParkingLot;
import model.Ticket;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class LinearBillCalculationStrategy implements BillCalculationStrategy {
    @Override
    public double calculateBill(ParkingLot parkingLot, Ticket ticket) {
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
