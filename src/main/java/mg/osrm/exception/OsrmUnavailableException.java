package mg.osrm.exception;

public class OsrmUnavailableException extends RuntimeException {

    public OsrmUnavailableException(String message) {
        super(message);
    }
}