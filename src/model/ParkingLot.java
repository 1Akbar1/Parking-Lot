package model;

import model.constants.ParkingLotStatus;
import model.constants.VehicleType;

import java.time.LocalDateTime;
import java.util.List;

public class ParkingLot extends BaseModel{
    private String name;
    private String address;
    private List<ParkingFloor> parkingFloors;
    private ParkingLotStatus parkingLotStatus;
    private List<VehicleType> vehicleTypes;
    private int capacity;
    private int occupiedSlots;

    public int getOccupiedSlots() {
        return occupiedSlots;
    }

    public void setOccupiedSlots(int occupiedSlots) {
        this.occupiedSlots = occupiedSlots;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }

    public void setParkingFloors(List<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
    }

    public ParkingLotStatus getParkingLotStatus() {
        return parkingLotStatus;
    }

    public void setParkingLotStatus(ParkingLotStatus parkingLotStatus) {
        this.parkingLotStatus = parkingLotStatus;
    }

    public List<VehicleType> getVehicleTypes() {
        return vehicleTypes;
    }

    public void setVehicleTypes(List<VehicleType> vehicleTypes) {
        this.vehicleTypes = vehicleTypes;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public ParkingLot() {
    }

    public ParkingLot(int id, LocalDateTime createdAt, LocalDateTime updatedAt, String createdBy, String updatedBy, String address, String name, List<ParkingFloor> parkingFloors, ParkingLotStatus parkingLotStatus, List<VehicleType> vehicleTypes, int capacity, int occupiedSlots) {
        super(id, createdAt, updatedAt, createdBy, updatedBy);
        this.address = address;
        this.name = name;
        this.parkingFloors = parkingFloors;
        this.parkingLotStatus = parkingLotStatus;
        this.vehicleTypes = vehicleTypes;
        this.capacity = capacity;
        this.occupiedSlots = occupiedSlots;
    }
}
