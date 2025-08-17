
package com.example.shop.service;

import com.example.shop.model.CartItem;
import com.example.shop.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartItemRepository repo;

    public CartService(CartItemRepository repo) {
        this.repo = repo;
    }

    public List<CartItem> all() { return repo.findAll(); }

    public CartItem add(CartItem item) { return repo.save(item); }

    public void remove(Long id) { repo.deleteById(id); }

    public void clear() { repo.deleteAll(); }
}
