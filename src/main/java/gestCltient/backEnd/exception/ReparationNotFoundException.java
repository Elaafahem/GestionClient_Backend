package gestCltient.backEnd.exception;

public class ReparationNotFoundException extends RuntimeException {
    public ReparationNotFoundException(Long id) {
        super("Could not find the reparation with id " + id);
    }
}
