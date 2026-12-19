
package com.medicare.backend.controller;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.medicare.backend.entity.Medicine;
import com.medicare.backend.entity.Order;
import com.medicare.backend.entity.User;

import com.medicare.backend.service.MedicineService;
import com.medicare.backend.service.OrderService;
import com.medicare.backend.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final MedicineService medicineService;
    private final OrderService orderService;
    private final UserRepository userRepository;

    public AdminController(
            MedicineService medicineService,
            OrderService orderService,
            UserRepository userRepository) {

        this.medicineService = medicineService;
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    // Get all users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get all medicines
    @GetMapping("/medicines")
    public List<Medicine> getAllMedicines() {
        return medicineService.getAllMedicines();
    }

    // Admin adds a new medicine
    @PostMapping("/medicines")
    public ResponseEntity<?> addMedicine(@RequestBody Medicine medicine) {
        try {
            Medicine savedMedicine = medicineService.addMedicine(medicine);
            return ResponseEntity.ok(savedMedicine);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get all orders
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
 // Admin updates medicine details
    @PutMapping("/medicines/{id}")
    public ResponseEntity<?> updateMedicine(
            @PathVariable Long id,
            @RequestBody Medicine medicine) {

        try {
            Medicine updatedMedicine =
                    medicineService.updateMedicine(id, medicine);

            return ResponseEntity.ok(updatedMedicine);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
 // Admin deletes a medicine
    @DeleteMapping("/medicines/{id}")
    public ResponseEntity<?> deleteMedicine(@PathVariable Long id) {
        try {
            medicineService.deleteMedicine(id);

            return ResponseEntity.ok(
                "Medicine deleted successfully"
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Admin dashboard summary
    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardSummary() {

        Map<String, Object> summary = new HashMap<>();

        summary.put("totalUsers", userRepository.count());

        summary.put("totalMedicines",
                medicineService.getAllMedicines().size());

        summary.put("totalOrders",
                orderService.getAllOrders().size());

        return summary;
    }
}
