package iv.adoptlymedia.application.saga.orchestrators;

import iv.adoptlymedia.application.saga.helpers.SagaErrorMapper;
import iv.adoptlymedia.application.saga.services.DeleteImageStateService;
import iv.adoptlymedia.application.services.ImageService;
import iv.adoptlymedia.domain.saga.commands.DeleteImageCommand;
import iv.adoptlymedia.domain.saga.replies.DeleteImageFailedReply;
import iv.adoptlymedia.domain.saga.replies.DeleteImageSuccessReply;
import iv.adoptlymedia.domain.saga.states.DeleteImageState;
import iv.adoptlymedia.domain.saga.steps.DeleteImageStep;
import iv.adoptlymedia.messaging.publisher.DeleteImagePublisher;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeleteImageOrchestrator {

    private final DeleteImageStateService deleteImageStateService;
    private final DeleteImagePublisher deleteImagePublisher;
    private final ImageService imageService;

    public void handleDeleteImageCommand(@Valid DeleteImageCommand cmd) {
        UUID sagaId = cmd.sagaId();

        try {
            DeleteImageState state = deleteImageStateService.getOrStartSaga(sagaId);
            if (state.getStep() != DeleteImageStep.Started) {
                return;
            }

            imageService.deleteImage(cmd.imageId());

            deleteImageStateService.markSuccess(sagaId);

            publishDeleteImageSuccessReply(sagaId);
        }
        catch (Exception ex) {
            SagaErrorMapper.SagaError error = SagaErrorMapper.map(ex);
            publishDeleteImageFailedReply(sagaId, error.code(), error.message());
            recoverCommand(sagaId);
        }
    }

    private void publishDeleteImageSuccessReply(UUID sagaId) {
        deleteImagePublisher.publishDeleteImageSuccessReply(
                DeleteImageSuccessReply.builder()
                        .sagaId(sagaId)
                        .build());
    }

    private void publishDeleteImageFailedReply(UUID sagaId,
                                               Integer status,
                                               String message) {
        deleteImagePublisher.publishDeleteImageFailedReply(
                DeleteImageFailedReply.builder()
                        .sagaId(sagaId)
                        .status(status)
                        .message(message)
                        .build());
    }

    public void recoverCommand(UUID sagaId) {
        DeleteImageState state = deleteImageStateService.getSagaState(sagaId);

        if (state != null && state.getStep() == DeleteImageStep.Started) {
            deleteImageStateService.markFailed(sagaId);
        }
    }
}
