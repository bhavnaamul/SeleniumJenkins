package exception;

public class WaitTimeoutException extends RuntimeException {

    public WaitTimeoutException(
            String message) {

        super(message);
    }
}