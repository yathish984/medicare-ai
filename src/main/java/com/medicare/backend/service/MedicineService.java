
package com.medicare.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.medicare.backend.entity.Medicine;
import com.medicare.backend.repository.MedicineRepository;

@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    // Add a new medicine
    public Medicine addMedicine(Medicine medicine) {
        medicine.setId(null);
        return medicineRepository.save(medicine);
    }

    // Get all medicines
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    // Get medicine by ID
    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with ID: " + id));
    }

    // Search medicine by name
    public List<Medicine> searchMedicines(String name) {
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }

    // Update medicine
    public Medicine updateMedicine(Long id, Medicine updatedMedicine) {
        Medicine existingMedicine = getMedicineById(id);

        existingMedicine.setName(updatedMedicine.getName());
        existingMedicine.setDescription(updatedMedicine.getDescription());
        existingMedicine.setManufacturer(updatedMedicine.getManufacturer());
        existingMedicine.setPrice(updatedMedicine.getPrice());
        existingMedicine.setStock(updatedMedicine.getStock());

        return medicineRepository.save(existingMedicine);
    }

    // Delete medicine
    public void deleteMedicine(Long id) {
        Medicine medicine = getMedicineById(id);
        medicineRepository.delete(medicine);
    }
}
