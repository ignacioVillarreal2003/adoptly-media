package iv.adoptlymedia.application.exceptions.badRequest;

public class CustomAuthenticationException extends BadRequestException {
    public CustomAuthenticationException() {
        super(
                "AUTHENTICATION",
                "Authentication failed."
        );
    }
}
