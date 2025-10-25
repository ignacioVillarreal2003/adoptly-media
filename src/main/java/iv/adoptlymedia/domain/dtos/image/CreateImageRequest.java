package iv.adoptlymedia.domain.dtos.image;

public record CreateImageRequest(
        String fileName,

        String base64Data
) {
}
