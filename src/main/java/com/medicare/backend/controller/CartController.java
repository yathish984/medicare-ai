
package com.medicare.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.medicare.backend.entity.CartItem;
import com.medicare.backend.service.CartService;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Add medicine to cart
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            Long medicineId = Long.valueOf(request.get("medicineId").toString());
            Integer quantity = Integer.valueOf(request.get("quantity").toString());

            CartItem item = cartService.addToCart(userId, medicineId, quantity);

            return ResponseEntity.ok(item);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // View cart items
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    // Calculate total cart price
    @GetMapping("/total/{userId}")
    public ResponseEntity<?> getCartTotal(@PathVariable Long userId) {

        return ResponseEntity.ok(
            Map.of(
                "userId", userId,
                "totalPrice", cartService.calculateCartTotal(userId)
            )
        );
    }

    // Remove medicine from cart
    @DeleteMapping("/remove/{userId}/{cartItemId}")
    public ResponseEntity<?> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long cartItemId) {

        try {
            cartService.removeFromCart(userId, cartItemId);

            return ResponseEntity.ok("Medicine removed from cart!");

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Update medicine quantity
    @PutMapping("/update/{userId}/{cartItemId}")
    public ResponseEntity<?> updateQuantity(
            @PathVariable Long userId,
            @PathVariable Long cartItemId,
            @RequestBody Map<String, Integer> request) {

        try {
            CartItem item = cartService.updateQuantity(
                userId,
                cartItemId,
                request.get("quantity")
            );

            return ResponseEntity.ok(item);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
