package edu.fbansept.e4demo26.services.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.reactive.function.client.WebClient;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GoogleSearchService {

    @Value("${google.api-key}")
    protected String apiKey;

    @Value("${google.cx}")
    protected String cx;

    private final WebClient webClient;

    public GoogleSearchService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public List<GoogleApiResponse.Item> search(String text) {

        URI uri = UriComponentsBuilder.fromHttpUrl("https://www.googleapis.com/customsearch/v1")
                .queryParam("q", text)
                .queryParam("key", apiKey)
                .queryParam("cx", cx)
                .queryParam("num", 10)
                .queryParam("hl", "fr")
                .queryParam("gl", "fr")
                .queryParam("lr", "lang_fr")
                .queryParam("safe", "medium")
                .build()
                .toUri();

        return webClient.get()
                .uri(uri)
                .retrieve()
                .bodyToMono(GoogleApiResponse.class)
                .blockOptional()
                .map(GoogleApiResponse::getItems)
                .orElse(List.of());

    }

}
