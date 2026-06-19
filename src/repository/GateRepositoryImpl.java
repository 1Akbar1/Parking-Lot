package repository;

import exception.ParkingLotNotFoundException;
import model.Gate;
import model.ParkingFloor;

import java.util.HashMap;
import java.util.Map;

public class GateRepositoryImpl implements GateRepository {
    Map<Integer, Gate> gateMap;
    private static int idCounter = 1;

    public GateRepositoryImpl() {
        gateMap = new HashMap<>();
    }

    @Override
    public Gate get(int id) {
        Gate gate = gateMap.get(id);
        if (gate == null) {
            throw new ParkingLotNotFoundException("Gate does not exist");
        }
        return gate;
    }

    @Override
    public void put(Gate gate) {
        gate.setId(idCounter++);
        gateMap.put(gate.getId(), gate);
        System.out.println("Gate added successfully");
    }
}
