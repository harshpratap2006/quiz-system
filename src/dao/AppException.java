package dao;

/**
 * Custom runtime exception for propagating database and application errors
 * to the UI layer instead of silently returning null.
 */
public class AppException extends RuntimeException {

    public AppException(String message) {
        super(message);
    }

    public AppException(String message, Throwable cause) {
        super(message, cause);
    }
}
