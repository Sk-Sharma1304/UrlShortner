package com.sk.UrlShortner.controller;

import com.sk.UrlShortner.dto.UrlRequest;
import com.sk.UrlShortner.dto.UrlResponse;
import com.sk.UrlShortner.service.ScrapingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@CrossOrigin(origins = "*")
public class UrlController {

    @Autowired
    private ScrapingService scrapingService;

    // API to create the short link
    @PostMapping("/api/hug")
    public UrlResponse hugUrl(@RequestBody UrlRequest request) throws Exception {
        return scrapingService.scrapeAndShorten(request.getTargetUrl());
    }

    // Endpoint to handle the redirection (e.g., localhost:8080/abc123)
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortCode) {
        String originalUrl = scrapingService.getOriginalUrl(shortCode);
        if (originalUrl != null) {
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(originalUrl))
                    .build();
        }
        return ResponseEntity.notFound().build();
    }
}