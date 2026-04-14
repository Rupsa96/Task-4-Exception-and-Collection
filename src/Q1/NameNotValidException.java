package Q1;

// Custom exception for invalid name
class NameNotValidException extends Exception {

    // Constructor to pass error message
    public NameNotValidException(String message) {
        super(message);
    }
}