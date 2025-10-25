package iv.adoptlymedia.messaging.listener;

import iv.adoptlymedia.application.saga.orchestrators.DeleteImageOrchestrator;
import iv.adoptlymedia.domain.saga.commands.DeleteImageCommand;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteImageListener {

    private final DeleteImageOrchestrator deleteImageOrchestrator;

    @Retryable(
            retryFor = { AmqpException.class, TransientDataAccessException.class },
            maxAttempts = 5,
            backoff = @Backoff(delay = 1000, multiplier = 2.0)
    )
    @RabbitListener(queues = "${rabbit.queue.delete-image-command}")
    public void handleDeleteImageCommand(@Valid @Payload DeleteImageCommand cmd) {
        deleteImageOrchestrator.handleDeleteImageCommand(cmd);
    }

    @Recover
    public void recoverInitiateUserCreationCommand(TransientDataAccessException ex, DeleteImageCommand cmd) {
        deleteImageOrchestrator.recoverCommand(cmd.sagaId());
    }
}
