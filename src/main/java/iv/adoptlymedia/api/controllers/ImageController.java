package iv.adoptlymedia.api.controllers;

import iv.adoptlymedia.application.services.ImageServiceImpl;
import iv.adoptlymedia.domain.dtos.image.ImageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api/v1/images")
@RequiredArgsConstructor
public class ImageController {

    private final ImageServiceImpl imageService;

    @GetMapping("{imagesIds}")
    public ResponseEntity<List<ImageResponse>> getImages(@PathVariable List<UUID> imagesIds) {
        List<ImageResponse> response = imageService.getImages(imagesIds);
        return ResponseEntity.ok(response);
    }
}