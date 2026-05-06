package com.urlshortening.urlshort.controller;

import com.urlshortening.urlshort.dto.ApiResponse;
import com.urlshortening.urlshort.service.UrlShortenerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/url")
public class UrlShortController {
    @Autowired
    public UrlShortenerService urlShortenerService;

    @PostMapping("/shorten")
    public ResponseEntity<ApiResponse<String>> createShortUrl(@RequestBody String originalUrl){
        String shortcode=urlShortenerService.createShortUrl(originalUrl);
        ApiResponse<String> response=new ApiResponse<>(true,shortcode,"Short URL created successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{shortcode}")
    public ResponseEntity<ApiResponse<String>> getOriginalUrl(@PathVariable String shortcode){
        String originalUrl= urlShortenerService.getOriginalUrl(shortcode);
        ApiResponse<String> response=new ApiResponse<>(true,originalUrl,"fetch original URL successfully");
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }
}
