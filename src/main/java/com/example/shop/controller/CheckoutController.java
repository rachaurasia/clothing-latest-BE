
package com.example.shop.controller;

import com.example.shop.config.PayPalClient;
import com.example.shop.model.OrderEntity;
import com.example.shop.service.CheckoutService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin(origins = "*")
public class CheckoutController {

    private final PayPalClient payPalClient;
    private final CheckoutService checkoutService;

    public CheckoutController(PayPalClient payPalClient, CheckoutService checkoutService) {
        this.payPalClient = payPalClient;
        this.checkoutService = checkoutService;
    }

    @PostMapping("/create")
    public Mono<ResponseEntity<Map>> create(@RequestBody Map<String,Object> body) {
        Double total = Double.parseDouble(body.get("total").toString());
        String currency = body.getOrDefault("currency","USD").toString();
        return payPalClient.createOrder(total, currency).map(ResponseEntity::ok);
    }

    @PostMapping("/capture/{orderId}")
    public Mono<ResponseEntity<Map>> capture(@PathVariable String orderId, @RequestBody Map<String,Object> payload) {
        return payPalClient.captureOrder(orderId).map(map -> {
            // Persist a simple order record (not parsing full response here)
            OrderEntity order = new OrderEntity();
            order.setPaypalOrderId(orderId);
            order.setStatus("COMPLETED");
            try {
                order.setTotalAmount(Double.parseDouble(payload.getOrDefault("total","0").toString()));
            } catch (Exception ex) {
                order.setTotalAmount(0.0);
            }
            checkoutService.saveOrder(order);
            return ResponseEntity.ok(map);
        });
    }
}
