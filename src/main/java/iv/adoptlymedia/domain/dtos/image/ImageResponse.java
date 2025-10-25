package iv.adoptlymedia.domain.dtos.image;

import iv.adoptlymedia.domain.models.Image;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImageResponse implements Serializable {
    private UUID id;
    private String fileName;
    private String url;

    public static ImageResponse fromEntity(Image image) {
        return ImageResponse.builder()
                .id(image.getId())
                .fileName(image.getFileName())
                .url(image.getUrl())
                .build();
    }
}
