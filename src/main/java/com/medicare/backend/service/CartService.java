
package com.medicare.backend.service;

import java.util.List;
import java.math.BigDecimal;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.medicare.backend.entity.CartItem;
import com.medicare.backend.entity.Medicine;
import com.medicare.backend.repository.CartItemRepository;
import com.medicare.backend.repository.MedicineRepository;

@Service
public class CartService {

    private final CartItemRepository cartRepository;
    private final MedicineRepository medicineRepository;

    public CartService(CartItemRepository cartRepository,
                       MedicineRepository medicineRepository) {
        this.cartRepository = cartRepository;
        this.medicineRepository = medicineRepository;
    }

    // Add medicine to cart
    public CartItem addToCart(Long userId, Long medicineId, Integer quantity) {

        if (userId == null || quantity == null || quantity <= 0) {
            throw new RuntimeException("Invalid user or quantity");
        }

        Medicine medicine = medicineRepository.findById(medicineId)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        if (medicine.getStock() == null || medicine.getStock() < quantity) {
            throw new RuntimeException("Insufficient medicine stock");
        }

        if (medicine.getPrice() == null ||
                medicine.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Invalid medicine price");
        }

        CartItem item = new CartItem();
        item.setUserId(userId);
        item.setMedicineId(medicine.getId());
        item.setMedicineName(medicine.getName());
        item.setQuantity(quantity);
        item.setPrice(medicine.getPrice());

        return cartRepository.save(item);
    }

    // View cart items
    public List<CartItem> getCart(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    // Update medicine quantity
    public CartItem updateQuantity(Long userId, Long cartItemId,
                                   Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        CartItem item = cartRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!Objects.equals(item.getUserId(), userId)) {
            throw new RuntimeException("Unauthorized cart access");
        }

        Medicine medicine = medicineRepository.findById(item.getMedicineId())
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        if (medicine.getStock() == null || medicine.getStock() < quantity) {
            throw new RuntimeException("Insufficient medicine stock");
        }

        item.setQuantity(quantity);
        item.setPrice(medicine.getPrice());

        return cartRepository.save(item);
    }

    // Remove medicine from cart
    public void removeFromCart(Long userId, Long cartItemId) {

        CartItem item = cartRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (!Objects.equals(item.getUserId(), userId)) {
            throw new RuntimeException("Unauthorized cart access");
        }

        cartRepository.delete(item);
    }

    // Calculate latest cart total and validate stock
    public BigDecimal calculateCartTotal(Long userId) {

        List<CartItem> cartItems = cartRepository.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Your cart is empty");
        }

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : cartItems) {

            Medicine medicine = medicineRepository.findById(item.getMedicineId())
                    .orElseThrow(() -> new RuntimeException("Medicine not found"));

            if (medicine.getStock() == null ||
                    medicine.getStock() < item.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for " + medicine.getName());
            }

            if (medicine.getPrice() == null ||
                    medicine.getPrice().compareTo(BigDecimal.ZERO) < 0) {
                throw new RuntimeException("Invalid medicine price");
            }

            BigDecimal itemTotal = medicine.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            total = total.add(itemTotal);
        }

        return total;
    }
}
