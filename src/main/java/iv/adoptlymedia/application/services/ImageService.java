package iv.adoptlymedia.application.services;

import iv.adoptlymedia.domain.dtos.image.CreateImageRequest;
import iv.adoptlymedia.domain.dtos.image.ImageResponse;

import java.util.List;
import java.util.UUID;

public interface ImageService {
    List<ImageResponse> getImages(List<UUID> imagesIds);

    ImageResponse createImage(CreateImageRequest request);

    void deleteImage(UUID imageId);
}
