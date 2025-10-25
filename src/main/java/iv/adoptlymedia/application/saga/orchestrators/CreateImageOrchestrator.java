package iv.adoptlymedia.application.saga.orchestrators;

import iv.adoptlymedia.application.saga.helpers.SagaErrorMapper;
import iv.adoptlymedia.application.saga.services.CreateImageStateService;
import iv.adoptlymedia.application.services.ImageService;
import iv.adoptlymedia.domain.dtos.image.CreateImageRequest;
import iv.adoptlymedia.domain.dtos.image.ImageResponse;
import iv.adoptlymedia.domain.saga.commands.CreateImageCommand;
import iv.adoptlymedia.domain.saga.replies.CreateImageFailedReply;
import iv.adoptlymedia.domain.saga.replies.CreateImageSuccessReply;
import iv.adoptlymedia.domain.saga.states.CreateImageState;
import iv.adoptlymedia.domain.saga.steps.CreateImageStep;
import iv.adoptlymedia.messaging.publisher.CreateImagePublisher;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CreateImageOrchestrator {

    private final CreateImageStateService createImageStateService;
    private final CreateImagePublisher createImagePublisher;
    private final ImageService imageService;

    public void handleCreateImageCommand(@Valid CreateImageCommand cmd) {
        UUID sagaId = cmd.sagaId();

        try {
            CreateImageState state = createImageStateService.getOrStartSaga(sagaId, cmd.fileName(), cmd.base64Data());
            if (state.getStep() != CreateImageStep.Started) {
                return;
            }

            ImageResponse imageResponse = imageService.createImage(new CreateImageRequest(cmd.fileName(), cmd.base64Data()));

            createImageStateService.markSuccess(sagaId);

            publishCreateImageSuccessReply(sagaId, imageResponse);
        }
        catch (Exception ex) {
            SagaErrorMapper.SagaError error = SagaErrorMapper.map(ex);
            publishCreateImageFailedReply(sagaId, error.code(), error.message());
            recoverCommand(sagaId);
        }
    }

    private void publishCreateImageSuccessReply(UUID sagaId,
                                                ImageResponse imageResponse) {
        createImagePublisher.publishCreateImageSuccessReply(
                CreateImageSuccessReply.builder()
                        .sagaId(sagaId)
                        .image(imageResponse)
                        .build());
    }

    private void publishCreateImageFailedReply(UUID sagaId,
                                                     Integer status,
                                                     String message) {
        createImagePublisher.publishCreateImageFailedReply(
                CreateImageFailedReply.builder()
                        .sagaId(sagaId)
                        .status(status)
                        .message(message)
                        .build());
    }

    public void recoverCommand(UUID sagaId) {
        CreateImageState state = createImageStateService.getSagaState(sagaId);

        if (state != null && state.getStep() == CreateImageStep.Started) {
            createImageStateService.markFailed(sagaId);
        }
    }
}
