package exception;


public class PersistanceException extends ScolariteException {

    private static final long serialVersionUID = 1L;

    public PersistanceException(String message) {
        super(message);
    }

    public PersistanceException(String message, Throwable cause) {
        super(message, cause);
    }
}