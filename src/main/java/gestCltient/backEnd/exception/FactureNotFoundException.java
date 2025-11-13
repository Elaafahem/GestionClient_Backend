package gestCltient.backEnd.exception;

public class FactureNotFoundException extends RuntimeException {
    public FactureNotFoundException(Long id) {
        super("Could not find the facture with id " + id);
    }
}
