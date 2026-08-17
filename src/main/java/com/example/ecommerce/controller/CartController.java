package com.example.ecommerce.controller;

import com.example.ecommerce.entity.CartItem;
import com.example.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public CartItem addToCart(
            @RequestBody Map<String, Object> data) {

        Long userId =
                Long.valueOf(
                        data.get("userId").toString());

        Long productId =
                Long.valueOf(
                        data.get("productId").toString());

        int quantity =
                Integer.parseInt(
                        data.get("quantity").toString());

        return cartService.addToCart(
                userId,
                productId,
                quantity);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable Long userId) {

        return cartService.getCart(userId);
    }

    @PutMapping("/{cartItemId}")
    public CartItem updateQuantity(
            @PathVariable Long cartItemId,
            @RequestParam int quantity) {

        return cartService.updateQuantity(
                cartItemId,
                quantity);
    }

    @DeleteMapping("/{cartItemId}")
    public String removeFromCart(
            @PathVariable Long cartItemId) {

        cartService.removeFromCart(cartItemId);

        return "Product removed from cart";
    }
}
