package gestCltient.backEnd.exception;

public class TypePieceNotFoundException extends RuntimeException {
    public TypePieceNotFoundException(Long id) {
        super("Could not find the type piece with id " + id);
    }
}
