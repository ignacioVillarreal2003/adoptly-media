package iv.adoptlymedia.application.exceptions.notFound;

import iv.adoptlymedia.application.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public abstract class NotFoundException extends ApiException {
    public NotFoundException(String message, String code) {
        super(HttpStatus.NOT_FOUND, code, message);
    }
}