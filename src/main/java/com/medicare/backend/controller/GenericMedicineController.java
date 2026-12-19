
package com.medicare.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.medicare.backend.entity.GenericMedicine;
import com.medicare.backend.service.GenericMedicineService;

@RestController
@RequestMapping("/api/generic-medicines")
@CrossOrigin(origins = "*")
public class GenericMedicineController {

    private final GenericMedicineService service;

    public GenericMedicineController(GenericMedicineService service) {
        this.service = service;
    }

    // Add generic medicine
    @PostMapping
    public ResponseEntity<GenericMedicine> addMedicine(
            @RequestBody GenericMedicine medicine) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.addGenericMedicine(medicine));
    }

    // Get all generic medicines
    @GetMapping
    public ResponseEntity<List<GenericMedicine>> getAllMedicines() {
        return ResponseEntity.ok(service.getAllGenericMedicines());
    }

    // Get medicine by ID
    @GetMapping("/{id}")
    public ResponseEntity<GenericMedicine> getMedicineById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getGenericMedicineById(id));
    }

    // Search by generic name
    @GetMapping("/search/generic")
    public ResponseEntity<List<GenericMedicine>> searchByGenericName(
            @RequestParam String name) {

        return ResponseEntity.ok(service.searchByGenericName(name));
    }

    // Search by brand name
    @GetMapping("/search/brand")
    public ResponseEntity<List<GenericMedicine>> searchByBrandName(
            @RequestParam String name) {

        return ResponseEntity.ok(service.searchByBrandName(name));
    }

    // Delete generic medicine
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMedicine(@PathVariable Long id) {

        service.deleteGenericMedicine(id);

        return ResponseEntity.ok("Generic medicine deleted successfully!");
    }
}
