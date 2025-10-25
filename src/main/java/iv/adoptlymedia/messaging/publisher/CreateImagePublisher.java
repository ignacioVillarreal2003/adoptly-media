package iv.adoptlymedia.messaging.publisher;

import iv.adoptlymedia.configuration.properties.RabbitProperties;
import iv.adoptlymedia.domain.saga.replies.CreateImageFailedReply;
import iv.adoptlymedia.domain.saga.replies.CreateImageSuccessReply;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateImagePublisher {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitProperties rabbitProperties;

    public void publishCreateImageSuccessReply(CreateImageSuccessReply reply) {
        rabbitTemplate.convertAndSend(
                rabbitProperties.getExchange().getMedia(),
                rabbitProperties.getRoutingKey().getCreateImageSuccessReply(),
                reply
        );
    }

    public void publishCreateImageFailedReply(CreateImageFailedReply reply) {
        rabbitTemplate.convertAndSend(
                rabbitProperties.getExchange().getMedia(),
                rabbitProperties.getRoutingKey().getCreateImageFailedReply(),
                reply
        );
    }
}
