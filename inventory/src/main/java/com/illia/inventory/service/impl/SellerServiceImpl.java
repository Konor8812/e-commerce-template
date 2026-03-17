package com.illia.inventory.service.impl;

import com.illia.inventory.config.properties.SellerServiceProperties;
import com.illia.inventory.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService {

    private final SellerServiceProperties properties;
    private final HttpClient client;

    @Override
    public boolean existsById(Long sellerId) {

        var uri = UriComponentsBuilder.fromUriString(properties.baseUrl())
                .path(properties.checkExistenceUrl())
                .buildAndExpand(sellerId)
                .toUri();

        var request = HttpRequest.newBuilder()
                .GET()
                .uri(uri)
                .build();

        try {
            var response = client.send(request, HttpResponse.BodyHandlers.discarding());

            return response.statusCode() == 200;
        } catch (Exception e) {
            throw new RuntimeException("Seller service unavailable", e);
        }
    }
}