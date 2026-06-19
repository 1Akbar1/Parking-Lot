package model;

import java.time.LocalDateTime;

public class Ticket extends BaseModel{
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private Gate entryGate;
    private Vehicle vehicle;

    public Ticket() {
    }

    public Ticket(ParkingSpot parkingSpot, LocalDateTime entryTime, LocalDateTime exitTime, Gate entryGate, Vehicle vehicle) {
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        this.entryGate = entryGate;
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public Gate getEntryGate() {
        return entryGate;
    }

    public void setEntryGate(Gate entryGate) {
        this.entryGate = entryGate;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}
