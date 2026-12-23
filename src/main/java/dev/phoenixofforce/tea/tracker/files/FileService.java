package dev.phoenixofforce.tea.tracker.files;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import jakarta.transaction.Transactional;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileService {

    private static final Map<String, String> FILE_TYPES = Map.of(
        "image/png",
        "png",
        "image/jpeg",
        "jpg",
        "image/webp",
        "webp");

    @Value("${chafynch.data_path}")
    private String dataBasePath;

    private final ImageRepository repository;

    public List<String> getAll() {
        return repository.findAll()
            .stream()
            .map(e -> e.getId().toString())
            .toList();
    }

    @Transactional
    public Image store(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        if (!FILE_TYPES.containsKey(file.getContentType())) {
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        }

        String extension = FILE_TYPES.get(file.getContentType());
        Image image = new Image();
        image.setExtension(extension);
        image = repository.save(image);

        Path target = Paths.get(dataBasePath)
            .resolve("img")
            .resolve(image.getId().toString() + "." + image.getExtension());

        try (InputStream stream = file.getInputStream()) {
            log.info("Saved at {}", target.getParent().toAbsolutePath());
            Files.createDirectories(target.getParent());
            Files.copy(stream, target);
            return image;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Transactional
    public Resource load(String uuid) {
        Optional<Image> image = repository.findById(UUID.fromString(uuid));
        if (image.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        Path target = Paths.get(dataBasePath)
            .resolve("img")
            .resolve(image.get().getId().toString() + "." + image.get().getExtension());

        if (!target.toFile().exists()) {
            repository.delete(image.get());
            throw new ResponseStatusException(HttpStatus.GONE);
        }

        try {
            Resource resource = new UrlResource(target.toUri());
            if (resource.exists() && resource.isReadable()) {
                return resource;
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
