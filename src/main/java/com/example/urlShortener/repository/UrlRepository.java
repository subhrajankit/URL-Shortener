package com.example.urlShortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.urlShortener.model.Url;

public interface UrlRepository extends JpaRepository<Url, String> {
}
