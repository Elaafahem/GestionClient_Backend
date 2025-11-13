package gestCltient.backEnd.exception;

public class PieceRechangeNotFoundException extends RuntimeException {
    public PieceRechangeNotFoundException(Long id) {
        super("Could not find the piece rechange with id " + id);
    }
}
