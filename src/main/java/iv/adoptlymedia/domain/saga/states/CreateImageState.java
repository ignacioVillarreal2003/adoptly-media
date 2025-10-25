package iv.adoptlymedia.domain.saga.states;

import iv.adoptlymedia.domain.saga.steps.CreateImageStep;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.Instant;
import java.util.UUID;

@RedisHash(value = "create_user_state", timeToLive = 7200)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreateImageState {

    @Id
    private UUID sagaId;

    private String fileName;

    private String base64Data;

    private CreateImageStep step;

    private Instant createdAt;

    private Instant updatedAt;

    public CreateImageState(UUID sagaId, String fileName, String base64Data) {
        this.sagaId = sagaId;
        this.fileName = fileName;
        this.base64Data = base64Data;
        this.step = CreateImageStep.Started;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void markStep(CreateImageStep step) {
        this.step = step;
        this.updatedAt = Instant.now();
    }
}
