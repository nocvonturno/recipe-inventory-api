package com.recipe.controller;

import com.recipe.service.ImageUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@RestController
@RequestMapping("/images")
public class ImageUploadController {

    @Autowired
    private ImageUploadService imageUploadService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        String filename = imageUploadService.saveImage(file);
        return ResponseEntity.ok(Map.of("filename", filename));
    }

    @GetMapping("/{filename}")
    public ResponseEntity<UrlResource> getImage(@PathVariable String filename) throws IOException {
        Path path = imageUploadService.getUploadDir().resolve(filename);
        if (!Files.exists(path)) {
            return ResponseEntity.notFound().build();
        }
        MediaType mediaType = detectMediaType(filename);
        return ResponseEntity.ok().contentType(mediaType).body(new UrlResource(path.toUri()));
    }

    @DeleteMapping("/{filename}")
    public ResponseEntity<Void> deleteImage(@PathVariable String filename) throws IOException {
        var path = imageUploadService.getUploadDir().resolve(filename);
        Files.deleteIfExists(path);
        return ResponseEntity.noContent().build();
    }

    private MediaType detectMediaType(String filename) {
        String ext = filename.toLowerCase();
        if (ext.endsWith(".jpg") || ext.endsWith(".jpeg")) return MediaType.IMAGE_JPEG;
        if (ext.endsWith(".png")) return MediaType.IMAGE_PNG;
        if (ext.endsWith(".gif")) return MediaType.IMAGE_GIF;
        if (ext.endsWith(".webp")) return MediaType.parseMediaType("image/webp");
        if (ext.endsWith(".svg")) return MediaType.parseMediaType("image/svg+xml");
        return MediaType.APPLICATION_OCTET_STREAM;
    }
}
