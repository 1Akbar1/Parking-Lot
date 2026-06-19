package repository;

import model.Gate;

public interface GateRepository {
    Gate get(int id);
    void put(Gate gate);
}
