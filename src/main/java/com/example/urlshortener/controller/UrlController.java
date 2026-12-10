
package com.example.urlshortener.controller;

import com.example.urlshortener.entity.Url;
import com.example.urlshortener.service.UrlService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;
import java.util.Optional;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    // Create shortened URL
    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(
            @RequestBody Map<String, String> request) {

        String originalUrl = request.get("originalUrl");

        if (originalUrl == null || originalUrl.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "URL is required"));
        }

        // Validate URL
        try {
            URI uri = new URI(originalUrl);

            if (!("http".equalsIgnoreCase(uri.getScheme())
                    || "https".equalsIgnoreCase(uri.getScheme()))
                    || uri.getHost() == null) {

                return ResponseEntity.badRequest()
                        .body(Map.of("error",
                                "Please enter a valid HTTP or HTTPS URL"));
            }

        } catch (URISyntaxException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Invalid URL format"));
        }

        Url url = urlService.shortenUrl(originalUrl);

        String shortUrl =
                "http://localhost:8080/" + url.getShortCode();

        return ResponseEntity.ok(
                Map.of("shortUrl", shortUrl)
        );
    }

    // Redirect and track clicks
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        Optional<Url> optionalUrl =
                urlService.incrementClickCount(shortCode);

        if (optionalUrl.isPresent()) {

            return ResponseEntity
                    .status(HttpStatus.FOUND)
                    .location(URI.create(
                            optionalUrl.get().getOriginalUrl()
                    ))
                    .build();
        }

        return ResponseEntity.notFound().build();
    }
}
