package iv.adoptlymedia.application.exceptions.conflict;

import iv.adoptlymedia.application.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public abstract class ConflictException extends ApiException {
    public ConflictException(String message, String code) {
        super(HttpStatus.NOT_FOUND, code, message);
    }
}
