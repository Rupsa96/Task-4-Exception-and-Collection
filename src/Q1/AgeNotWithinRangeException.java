package Q1;

// Custom exception for invalid age
class AgeNotWithinRangeException extends Exception {

    // Constructor to pass error message
    public AgeNotWithinRangeException(String message) {
        super(message);
    }
}
