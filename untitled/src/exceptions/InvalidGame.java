package exceptions;

public class InvalidGame extends RuntimeException {
    public InvalidGame(String message) {
        super(message);
    }
}
