package exception;

public class ShipSizeException extends RuntimeException {
    public ShipSizeException() {
        super("Size must be greater than 0");
    }
}
