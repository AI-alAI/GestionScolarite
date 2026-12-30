package exception;


public class ScolariteException extends Exception {

    private static final long serialVersionUID = 1L;

    public ScolariteException(String message) {
        super(message);
    }

    public ScolariteException(String message, Throwable cause) {
        super(message, cause);
    }
}