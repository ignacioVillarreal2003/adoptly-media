package iv.adoptlymedia.domain.saga.replies;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateImageFailedReply implements Serializable {
    private UUID sagaId;
    private int status;
    private String message;
}
