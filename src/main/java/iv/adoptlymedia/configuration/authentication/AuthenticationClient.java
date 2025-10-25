package iv.adoptlymedia.configuration.authentication;

import iv.adoptlymedia.domain.dtos.AuthenticationUser;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "authentication-service", url = "${clients.authentication-service-url}")
public interface AuthenticationClient {

    @PostMapping("api/v1/verify")
    AuthenticationUser verifyToken(@RequestHeader("Authorization") String authenticationHeader);
}
