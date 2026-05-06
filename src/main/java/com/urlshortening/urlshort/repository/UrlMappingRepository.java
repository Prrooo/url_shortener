package com.urlshortening.urlshort.repository;

import com.urlshortening.urlshort.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping,Integer> {
    Optional<UrlMapping> findByShortcode(String shortcode);

    Optional<UrlMapping> findByUrl(String url);
}
