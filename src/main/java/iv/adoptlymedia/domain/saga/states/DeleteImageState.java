package iv.adoptlymedia.domain.saga.states;

import iv.adoptlymedia.domain.saga.steps.CreateImageStep;
import iv.adoptlymedia.domain.saga.steps.DeleteImageStep;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.Instant;
import java.util.UUID;

@RedisHash(value = "create_user_state", timeToLive = 7200)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DeleteImageState {

    @Id
    private UUID sagaId;

    private DeleteImageStep step;

    private Instant createdAt;

    private Instant updatedAt;

    public DeleteImageState(UUID sagaId) {
        this.sagaId = sagaId;
        this.step = DeleteImageStep.Started;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void markStep(DeleteImageStep step) {
        this.step = step;
        this.updatedAt = Instant.now();
    }
}
