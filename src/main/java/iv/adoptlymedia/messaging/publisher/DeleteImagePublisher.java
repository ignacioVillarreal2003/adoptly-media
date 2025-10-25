package iv.adoptlymedia.messaging.publisher;

import iv.adoptlymedia.configuration.properties.RabbitProperties;
import iv.adoptlymedia.domain.saga.replies.DeleteImageFailedReply;
import iv.adoptlymedia.domain.saga.replies.DeleteImageSuccessReply;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteImagePublisher {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitProperties rabbitProperties;

    public void publishDeleteImageSuccessReply(DeleteImageSuccessReply reply) {
        rabbitTemplate.convertAndSend(
                rabbitProperties.getExchange().getMedia(),
                rabbitProperties.getRoutingKey().getDeleteImageSuccessReply(),
                reply
        );
    }

    public void publishDeleteImageFailedReply(DeleteImageFailedReply reply) {
        rabbitTemplate.convertAndSend(
                rabbitProperties.getExchange().getMedia(),
                rabbitProperties.getRoutingKey().getDeleteImageFailedReply(),
                reply
        );
    }
}
