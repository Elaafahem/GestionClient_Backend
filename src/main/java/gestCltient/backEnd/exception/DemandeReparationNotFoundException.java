package gestCltient.backEnd.exception;

public class DemandeReparationNotFoundException extends RuntimeException {
    public DemandeReparationNotFoundException(Long id) {
        super("Could not find the demande reparation with id " + id);
    }
}
