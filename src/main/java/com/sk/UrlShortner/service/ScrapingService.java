package com.sk.UrlShortner.service;

import com.sk.UrlShortner.dto.UrlResponse;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ScrapingService {
    // Store mappings in memory (In a real app, use a Database/Redis)
    private final Map<String, String> urlStorage = new ConcurrentHashMap<>();

    public UrlResponse scrapeAndShorten(String url) throws Exception {
        // 1. Scraping Logic
        Document doc = Jsoup.connect(url).userAgent("Mozilla/5.0").get();
        String title = doc.title();
        String desc = doc.select("meta[name=description]").attr("content");
        String image = doc.select("meta[property=og:image]").attr("content");

        // 2. Shortening Logic
        String shortCode = UUID.randomUUID().toString().substring(0, 6);
        urlStorage.put(shortCode, url); // Save the mapping

        String shortUrl = "http://localhost:8080/" + shortCode;

        return new UrlResponse(
                title,
                desc.isEmpty() ? "No description available" : desc,
                image,
                shortUrl
        );
    }

    public String getOriginalUrl(String code) {
        return urlStorage.get(code);
    }
}