package com.example.urlShortener.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Url {
    @Id
    private String id;

    private String longUrl;

    public String getId(String id){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    public String getLongUrl() {
        return longUrl;
    }
    public void setLongUrl(String longUrl){
        this.longUrl = longUrl;
    }
}
