package dev.phoenixofforce.tea.tracker.files;

import lombok.RequiredArgsConstructor;

import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService service;

    @GetMapping
    public List<String> getAll() {
        return service.getAll();
    }

    @GetMapping("/{name}")
    @ResponseBody
    public ResponseEntity<Resource> serve(@PathVariable String name) {
        Resource file = service.load(name);
        if (file == null) return ResponseEntity.notFound().build();
        MediaType type = MediaTypeFactory.getMediaType(file).orElse(MediaType.IMAGE_PNG);
        return ResponseEntity.ok()
            .contentType(type)
            .body(file);
    }

    @PostMapping
    public Image uploadFile(@RequestParam MultipartFile file) {
        return service.store(file);
    }

}
