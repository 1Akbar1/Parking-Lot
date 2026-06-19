package model;

import model.constants.GateType;

public class Gate extends BaseModel {
    private int GateNumber;
    private GateType gateType;
    private String operatorName;

    public Gate() {
    }

    public Gate(int gateNumber, GateType gateType, String operatorName) {
        GateNumber = gateNumber;
        this.gateType = gateType;
        this.operatorName = operatorName;
    }

    public int getGateNumber() {
        return GateNumber;
    }

    public void setGateNumber(int gateNumber) {
        GateNumber = gateNumber;
    }

    public GateType getGateType() {
        return gateType;
    }

    public void setGateType(GateType gateType) {
        this.gateType = gateType;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }
}
