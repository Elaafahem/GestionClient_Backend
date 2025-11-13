package gestCltient.backEnd.exception;

public class AppareilNotFoundException extends RuntimeException {
    public AppareilNotFoundException(Long id) {
        super("Could not find the appareil with id " + id);
    }
}
