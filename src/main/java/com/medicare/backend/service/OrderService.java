
package com.medicare.backend.service;
import com.medicare.backend.service.CartService;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.medicare.backend.entity.Order;
import com.medicare.backend.entity.OrderItem;
import com.medicare.backend.entity.CartItem;
import com.medicare.backend.entity.Medicine;

import com.medicare.backend.repository.OrderRepository;
import com.medicare.backend.repository.OrderItemRepository;
import com.medicare.backend.repository.CartItemRepository;
import com.medicare.backend.repository.MedicineRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartRepository;
    private final MedicineRepository medicineRepository;
    private final CartService cartService;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            CartItemRepository cartRepository,
            MedicineRepository medicineRepository,
            CartService cartService) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
        this.medicineRepository = medicineRepository;
        this.cartService = cartService;
    }

    // Place order from shopping cart
    @Transactional
    public Order placeOrderFromCart(Long userId) {

        if (userId == null) {
            throw new RuntimeException("User ID is required");
        }

        List<CartItem> cartItems = cartService.getCart(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Your cart is empty");
        }

        BigDecimal totalAmount =
                cartService.calculateCartTotal(userId);

        // Create and save order
        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("PLACED");

        Order savedOrder = orderRepository.save(order);

        // Create order item records and reduce stock
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {

            Medicine medicine = medicineRepository
                    .findById(cartItem.getMedicineId())
                    .orElseThrow(() ->
                            new RuntimeException("Medicine not found"));

            if (medicine.getStock() == null ||
                    medicine.getStock() < cartItem.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for " + medicine.getName());
            }

            // Reduce medicine stock
            medicine.setStock(
                    medicine.getStock() - cartItem.getQuantity());

            medicineRepository.save(medicine);

            // Save purchased medicine details
            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(savedOrder.getId());
            orderItem.setMedicineId(medicine.getId());
            orderItem.setMedicineName(medicine.getName());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(medicine.getPrice());

            orderItems.add(orderItem);
        }

        orderItemRepository.saveAll(orderItems);

        // Clear cart after successful checkout
        cartRepository.deleteAll(cartItems);

        return savedOrder;
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get orders by user
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // Get order by ID
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    // Get items belonging to an order
    public List<OrderItem> getOrderItems(Long orderId) {

        getOrderById(orderId);

        return orderItemRepository.findByOrderId(orderId);
    }

    // Update order status
    public Order updateOrderStatus(Long orderId, String status) {

        Order order = getOrderById(orderId);
        order.setStatus(status);

        return orderRepository.save(order);
    }

    // Cancel order
    public Order cancelOrder(Long orderId) {

        Order order = getOrderById(orderId);
        order.setStatus("CANCELLED");

        return orderRepository.save(order);
    }
}
