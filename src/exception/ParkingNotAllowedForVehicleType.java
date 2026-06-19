package exception;

public class ParkingNotAllowedForVehicleType extends RuntimeException {
    public ParkingNotAllowedForVehicleType() {
        super();
    }

    public ParkingNotAllowedForVehicleType(String message) {
        super(message);
    }

    public ParkingNotAllowedForVehicleType(String message, Throwable cause) {
        super(message, cause);
    }

    public ParkingNotAllowedForVehicleType(Throwable cause) {
        super(cause);
    }

    protected ParkingNotAllowedForVehicleType(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
