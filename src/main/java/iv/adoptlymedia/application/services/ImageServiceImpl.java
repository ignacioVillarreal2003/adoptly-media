package iv.adoptlymedia.application.services;

import iv.adoptlymedia.domain.dtos.image.CreateImageRequest;
import iv.adoptlymedia.domain.dtos.image.ImageResponse;
import iv.adoptlymedia.domain.models.Image;
import iv.adoptlymedia.infrastructure.persistence.azure.BlobStorageRepository;
import iv.adoptlymedia.infrastructure.persistence.repositories.ImageRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
@AllArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepository imageRepository;
    private final BlobStorageRepository azureBlobStorageService;

    @Transactional
    @Override
    public List<ImageResponse> getImages(List<UUID> imagesIds) {
        List<Image> images = new ArrayList<>();

        imagesIds.forEach(imageId -> {
            Image image = imageRepository.findById(imageId).orElse(null);
            if (image != null) {
                image.setUrl(azureBlobStorageService.getPublicImageUrl(image.getUrl()));
                images.add(image);
            }
        });

        return images.stream()
                .map(ImageResponse::fromEntity)
                .toList();
    }

    @Transactional
    @Override
    public ImageResponse createImage(CreateImageRequest request) {
        byte[] imageBytes = Base64.getDecoder().decode(request.base64Data());

        String url = azureBlobStorageService.uploadImage(imageBytes);

        Image newImage = Image.builder()
                .fileName(request.fileName())
                .url(url)
                .build();

        Image savedImage = imageRepository.save(newImage);

        return ImageResponse.fromEntity(savedImage);
    }



    @Transactional
    @Override
    public void deleteImage(UUID imageId) {
        Image image = imageRepository.findById(imageId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        azureBlobStorageService.deleteImage(image.getUrl());

        imageRepository.delete(image);
    }
}