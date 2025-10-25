package iv.adoptlymedia.application.exceptions.unauthorized;

import iv.adoptlymedia.application.exceptions.ApiException;
import org.springframework.http.HttpStatus;

public abstract class UnauthorizedException extends ApiException {
  public UnauthorizedException(String message, String code) {
    super(HttpStatus.UNAUTHORIZED, code, message);
  }
}
