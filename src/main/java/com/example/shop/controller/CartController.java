
package com.example.shop.controller;

import com.example.shop.model.CartItem;
import com.example.shop.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @GetMapping
    public List<CartItem> all() { return service.all(); }

    @PostMapping
    public CartItem add(@RequestBody CartItem item) { return service.add(item); }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) { service.remove(id); }

    @DeleteMapping("/clear")
    public void clear() { service.clear(); }
}
