
package com.example.shop.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Component
public class PayPalClient {

    @Value("${paypal.client-id}")
    private String clientId;

    @Value("${paypal.client-secret}")
    private String clientSecret;

    @Value("${paypal.base-url}")
    private String baseUrl;

    private final WebClient webClient = WebClient.builder().build();

    private Mono<String> getAccessToken() {
        String auth = Base64.getEncoder().encodeToString((clientId + ":" + clientSecret).getBytes(StandardCharsets.UTF_8));
        return webClient.post()
                .uri(baseUrl + "/v1/oauth2/token")
                .header(HttpHeaders.AUTHORIZATION, "Basic " + auth)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData("grant_type", "client_credentials"))
                .retrieve().bodyToMono(Map.class)
                .map(m -> (String) m.get("access_token"));
    }

    public Mono<Map> createOrder(Double total, String currency) {
        return getAccessToken().flatMap(token -> {
            Map<String, Object> order = Map.of(
                    "intent", "CAPTURE",
                    "purchase_units", List.of(Map.of("amount", Map.of("currency_code", currency, "value", String.format(Locale.US, "%.2f", total))))
            );
            return webClient.post()
                    .uri(baseUrl + "/v2/checkout/orders")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(order)
                    .retrieve().bodyToMono(Map.class);
        });
    }

    public Mono<Map> captureOrder(String orderId) {
        return getAccessToken().flatMap(token -> webClient.post()
                .uri(baseUrl + "/v2/checkout/orders/" + orderId + "/capture")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve().bodyToMono(Map.class));
    }
}
