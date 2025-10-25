package iv.adoptlymedia.messaging.listener;

import iv.adoptlymedia.application.saga.orchestrators.CreateImageOrchestrator;
import iv.adoptlymedia.domain.saga.commands.CreateImageCommand;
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
public class CreateImageListener {

    private final CreateImageOrchestrator createImageOrchestrator;

    @Retryable(
            retryFor = { AmqpException.class, TransientDataAccessException.class },
            maxAttempts = 5,
            backoff = @Backoff(delay = 1000, multiplier = 2.0)
    )
    @RabbitListener(queues = "${rabbit.queue.create-image-command}")
    public void handleCreateImageCommand(@Valid @Payload CreateImageCommand cmd) {
        createImageOrchestrator.handleCreateImageCommand(cmd);
    }

    @Recover
    public void recoverInitiateUserCreationCommand(TransientDataAccessException ex, CreateImageCommand cmd) {
        createImageOrchestrator.recoverCommand(cmd.sagaId());
    }
}
