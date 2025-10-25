package iv.adoptlymedia.application.saga.services;

import iv.adoptlymedia.application.exceptions.notFound.SagaNotFoundException;
import iv.adoptlymedia.domain.saga.states.DeleteImageState;
import iv.adoptlymedia.domain.saga.steps.DeleteImageStep;
import iv.adoptlymedia.infrastructure.persistence.repositories.DeleteImageStateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeleteImageStateService {

    private final DeleteImageStateRepository deleteImageStateRepository;

    public DeleteImageState getOrStartSaga(UUID sagaId) {
        return deleteImageStateRepository.findById(sagaId)
                .orElseGet(() -> deleteImageStateRepository.save(new DeleteImageState(sagaId)));
    }

    public DeleteImageState getSagaState(UUID sagaId) {
        return deleteImageStateRepository.findById(sagaId)
                .orElseThrow(SagaNotFoundException::new);
    }

    public void markSuccess(UUID sagaId) {
        DeleteImageState state = deleteImageStateRepository.findById(sagaId)
                .orElseThrow(SagaNotFoundException::new);
        state.markStep(DeleteImageStep.Success);
        deleteImageStateRepository.save(state);
    }

    public void markFailed(UUID sagaId) {
        DeleteImageState state = deleteImageStateRepository.findById(sagaId)
                .orElseThrow(SagaNotFoundException::new);
        state.markStep(DeleteImageStep.Failed);
        deleteImageStateRepository.save(state);
    }
}
