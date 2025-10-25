package iv.adoptlymedia.domain.saga.commands;

import java.util.UUID;

public record CreateImageCommand(
        UUID sagaId,
        String fileName,
        String base64Data
) {
}
