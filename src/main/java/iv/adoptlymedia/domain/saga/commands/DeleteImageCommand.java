package iv.adoptlymedia.domain.saga.commands;

import java.util.UUID;

public record DeleteImageCommand(
        UUID sagaId,
        UUID imageId
) {
}
