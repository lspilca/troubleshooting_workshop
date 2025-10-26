package com.ridingschool.controller;

import com.ridingschool.cache.AvatarCache;
import com.ridingschool.dto.AvatarInfo;
import com.ridingschool.dto.ErrorResponse;
import com.ridingschool.dto.UploadResponse;
import jakarta.validation.constraints.Min;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;

@RestController
@RequestMapping("/ex3")
@Validated
@ConditionalOnProperty(prefix = "exercises.ex3", name = "enabled", havingValue = "true", matchIfMissing = false)
public class AvatarController {

    private final AvatarCache cache;

    public AvatarController(AvatarCache cache) {
        this.cache = cache;
    }

    @PostMapping(path = "/avatar/{riderId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<UploadResponse> upload(@PathVariable @Min(1) Long riderId,
                                                 @RequestBody MultipartFile file) throws IOException {
        byte[] bytes = file.getBytes();
        cache.put(riderId, bytes);
        var body = new UploadResponse(riderId, bytes.length, "Avatar uploaded");
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping(path = "/avatar/{riderId}")
    public ResponseEntity<byte[]> get(@PathVariable @Min(1) Long riderId) {
        byte[] bytes = cache.get(riderId);
        if (bytes == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(bytes);
    }

    @GetMapping(path = "/avatar/{riderId}/info")
    public ResponseEntity<AvatarInfo> info(@PathVariable @Min(1) Long riderId) {
        AvatarInfo info = cache.info(riderId);
        if (info == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(info);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> onError(Exception ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), Instant.now()));
    }
}
