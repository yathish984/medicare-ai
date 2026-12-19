
package com.medicare.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.medicare.backend.entity.GenericMedicine;
import com.medicare.backend.repository.GenericMedicineRepository;

@Service
public class GenericMedicineService {

    private final GenericMedicineRepository repository;

    public GenericMedicineService(GenericMedicineRepository repository) {
        this.repository = repository;
    }

    // Add generic medicine
    public GenericMedicine addGenericMedicine(GenericMedicine medicine) {
        medicine.setId(null);
        return repository.save(medicine);
    }

    // Get all generic medicines
    public List<GenericMedicine> getAllGenericMedicines() {
        return repository.findAll();
    }

    // Get medicine by ID
    public GenericMedicine getGenericMedicineById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Generic medicine not found: " + id));
    }

    // Search by generic name
    public List<GenericMedicine> searchByGenericName(String name) {
        return repository.findByGenericNameContainingIgnoreCase(name);
    }

    // Search by brand name
    public List<GenericMedicine> searchByBrandName(String name) {
        return repository.findByBrandNameContainingIgnoreCase(name);
    }

    // Delete generic medicine
    public void deleteGenericMedicine(Long id) {
        GenericMedicine medicine = getGenericMedicineById(id);
        repository.delete(medicine);
    }
}
