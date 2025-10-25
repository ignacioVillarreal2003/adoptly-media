package iv.adoptlymedia.configuration.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "rabbitmq")
@Getter
@Setter
public class RabbitProperties {

    private Exchange exchange;
    private Queues queue;
    private RoutingKeys routingKey;

    @Getter
    @Setter
    public static class Exchange {
        private String media;
    }

    @Getter
    @Setter
    public static class Queues {
        private String createImageCommand;
        private String createImageSuccessReply;
        private String createImageFailedReply;
        private String deleteImageCommand;
        private String deleteImageSuccessReply;
        private String deleteImageFailedReply;
    }

    @Getter
    @Setter
    public static class RoutingKeys {
        private String createImageCommand;
        private String createImageSuccessReply;
        private String createImageFailedReply;
        private String deleteImageCommand;
        private String deleteImageSuccessReply;
        private String deleteImageFailedReply;
    }
}