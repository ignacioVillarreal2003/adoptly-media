package iv.adoptlymedia.application.exceptions.forbidden;

import iv.adoptlymedia.application.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public abstract class ForbiddenException extends ApiException {
    public ForbiddenException(String message, String code) {
        super(HttpStatus.FORBIDDEN, code, message);
    }
}
