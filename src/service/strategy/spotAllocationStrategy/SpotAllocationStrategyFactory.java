package service.strategy.spotAllocationStrategy;

public class SpotAllocationStrategyFactory {
    public static SpotAllocationStrategy createSpotAllocationStrategy(AllocationStrategy allocationStrategy){
        return new LinearParkingSpotAllocationStrategy();
    }
}
