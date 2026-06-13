package exception;

public class SpaceNotFoundException extends RuntimeException {
    public SpaceNotFoundException(String spaceId) {
        super("Study space not found: " + spaceId);
    }
}
