package iv.adoptlymedia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AdoptlyMediaApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdoptlyMediaApplication.class, args);
    }

}
