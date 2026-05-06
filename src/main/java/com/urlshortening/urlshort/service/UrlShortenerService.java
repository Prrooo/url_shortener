package com.urlshortening.urlshort.service;

import com.urlshortening.urlshort.expections.UrlNotFoundException;
import com.urlshortening.urlshort.model.UrlMapping;
import com.urlshortening.urlshort.repository.UrlMappingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UrlShortenerService {

    @Autowired
    private UrlMappingRepository urlMappingRepository;

    @Transactional
    public String createShortUrl(String originalUrl) {

        Optional<UrlMapping> existing = urlMappingRepository.findByUrl(originalUrl);
        if (existing.isPresent()) {
            return existing.get().getShortcode();
        }

        UrlMapping urlMapping = new UrlMapping();
        urlMapping.setUrl(originalUrl);
        urlMapping.setCreatedAt(LocalDateTime.now());
        urlMapping.setUpdatedAt(LocalDateTime.now());
        urlMapping.setAccessCount(0);

        try {
            urlMapping = urlMappingRepository.save(urlMapping);

            String shortcode = generateShortCode(urlMapping.getId());

            urlMapping.setShortcode(shortcode);
            urlMappingRepository.save(urlMapping);

            return shortcode;

        } catch (DataIntegrityViolationException e) {
            return urlMappingRepository.findByUrl(originalUrl)
                    .map(UrlMapping::getShortcode)
                    .orElseThrow(() -> new RuntimeException("Failed to create short URL"));
        }
    }

    public String getOriginalUrl(String shortcode){
        return urlMappingRepository.findByShortcode(shortcode)
                .map(UrlMapping::getUrl)
                .orElseThrow(()->new UrlNotFoundException("Short url not found"));
    }

    public String generateShortCode(long num) {
        StringBuilder temp = new StringBuilder();
        String CHARACTER = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        while (num > 0) {
            temp.append(CHARACTER.charAt((int) (num % 62)));
            num /= 62;
        }

        return temp.reverse().toString();
    }
}
