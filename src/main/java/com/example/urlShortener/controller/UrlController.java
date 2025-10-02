package com.example.urlShortener.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.urlShortener.model.Url;
import com.example.urlShortener.repository.UrlRepository;

import java.util.UUID;

@RestController
public class UrlController {
    @Autowired
    private UrlRepository urlRepository;

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestParam String longUrl){
        String id = UUID.randomUUID().toString().substring(0,6);

        Url url = new Url();
        url.setId(id);
        url.setLongUrl(longUrl);

        urlRepository.save(url);

        String shortUrl = "http://localhost:8080/" + id;
        return ResponseEntity.ok(shortUrl);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Void> redirect(@PathVariable String id){
        return urlRepository.findById(id)
                .map(url -> ResponseEntity.status(302)
                    .header("Location", url.getLongUrl())
                    .<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}

