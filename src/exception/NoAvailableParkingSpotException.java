package exception;

public class NoAvailableParkingSpotException extends RuntimeException {
    public NoAvailableParkingSpotException(String parkingLotIsFull) {
    }

    public NoAvailableParkingSpotException() {
        super();
    }

    public NoAvailableParkingSpotException(String message, Throwable cause) {
        super(message, cause);
    }

    public NoAvailableParkingSpotException(Throwable cause) {
        super(cause);
    }

    protected NoAvailableParkingSpotException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
