package com.sk.UrlShortner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UrlResponse {
    private String title;
    private String description;
    private String ogImage;
    private String shortUrl;
}
