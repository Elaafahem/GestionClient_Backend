package gestCltient.backEnd.exception;

public class LoginNotFoundException extends RuntimeException {
    public LoginNotFoundException(Long id) {
        super("Could not find the login with id " + id);
    }
}
