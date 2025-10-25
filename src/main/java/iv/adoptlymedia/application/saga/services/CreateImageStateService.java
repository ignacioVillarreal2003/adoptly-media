package iv.adoptlymedia.application.saga.services;

import iv.adoptlymedia.application.exceptions.notFound.SagaNotFoundException;
import iv.adoptlymedia.domain.saga.states.CreateImageState;
import iv.adoptlymedia.domain.saga.steps.CreateImageStep;
import iv.adoptlymedia.infrastructure.persistence.repositories.CreateImageStateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateImageStateService {

    private final CreateImageStateRepository createImageStateRepository;

    public CreateImageState getOrStartSaga(UUID sagaId, String fileName, String base64Data) {
        return createImageStateRepository.findById(sagaId)
                .orElseGet(() -> createImageStateRepository.save(new CreateImageState(sagaId, fileName, base64Data)));
    }

    public CreateImageState getSagaState(UUID sagaId) {
        return createImageStateRepository.findById(sagaId)
                .orElseThrow(SagaNotFoundException::new);
    }

    public void markSuccess(UUID sagaId) {
        CreateImageState state = createImageStateRepository.findById(sagaId)
                .orElseThrow(SagaNotFoundException::new);
        state.markStep(CreateImageStep.Success);
        createImageStateRepository.save(state);
    }

    public void markFailed(UUID sagaId) {
        CreateImageState state = createImageStateRepository.findById(sagaId)
                .orElseThrow(SagaNotFoundException::new);
        state.markStep(CreateImageStep.Failed);
        createImageStateRepository.save(state);
    }


}
