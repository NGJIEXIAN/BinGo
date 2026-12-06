package com.bingo.backend.controller;

import com.bingo.backend.dto.AuthRequest;
import com.bingo.backend.dto.ScanResponse;
import com.bingo.backend.service.GeminiScanner;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Set;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ScannerController {

    private static final Set<String> ALLOWEDTYPE = Set.of("image/jpg", "image/jpeg", "image/png","image/webp", "image/heic","image/heif");
    private final GeminiScanner geminiScanner ;

    @PostMapping("/scan")
    public ScanResponse scan (@RequestParam("image") MultipartFile image) throws IOException {
        if (image.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Image file is empty");
        }

        String type = image.getContentType();
        if(type==null || !ALLOWEDTYPE.contains(type.toLowerCase())){
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Only JPG, JPEG, PNG, WEBP, HEIC or HEIF image are allowed.");
        }

        return geminiScanner.scan(image.getBytes(), type);
    }

}
