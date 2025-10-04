public class FullQueueException extends Exception {

    /**
     * Default constructor for the exception.
     * It calls the constructor of the parent class (Exception).
     */
    public FullQueueException() {
        super();
    }

    /**
     * Constructor that accepts a custom error message.
     *
     * @param message A string containing the detail message.
     */
    public FullQueueException(String message) {
        super(message);
    }
}
