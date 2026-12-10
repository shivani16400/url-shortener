
package com.example.urlshortener.service;

import com.example.urlshortener.entity.Url;
import com.example.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    // Generate shortened URL
    public Url shortenUrl(String originalUrl) {

        Optional<Url> existingUrl =
                urlRepository.findByOriginalUrl(originalUrl);

        if (existingUrl.isPresent()) {
            return existingUrl.get();
        }

        String shortCode;

        do {
            shortCode = UUID.randomUUID()
                    .toString()
                    .substring(0, 6);

        } while (urlRepository.existsByShortCode(shortCode));

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(shortCode);
        url.setClickCount(0L);

        return urlRepository.save(url);
    }

    // Find original URL
    public Optional<Url> getOriginalUrl(String shortCode) {
        return urlRepository.findByShortCode(shortCode);
    }

    // Track clicks
    @Transactional
    public Optional<Url> incrementClickCount(String shortCode) {

        Optional<Url> optionalUrl =
                urlRepository.findByShortCode(shortCode);

        if (optionalUrl.isPresent()) {
            Url url = optionalUrl.get();
            url.setClickCount(url.getClickCount() + 1);

            return Optional.of(urlRepository.save(url));
        }

        return Optional.empty();
    }
}
