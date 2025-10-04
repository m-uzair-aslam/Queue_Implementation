public class EmptyQueueException extends Exception {

    /**
     * Default constructor for the exception.
     * It calls the constructor of the parent class (Exception).
     */
    public EmptyQueueException() {
        super();
    }

    /**
     * Constructor that accepts a custom error message.
     *
     * @param message A string containing the detail message.
     */
    public EmptyQueueException(String message) {
        super(message);
    }
}
