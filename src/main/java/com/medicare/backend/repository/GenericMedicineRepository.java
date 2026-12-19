
package com.medicare.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.medicare.backend.entity.GenericMedicine;

@Repository
public interface GenericMedicineRepository
        extends JpaRepository<GenericMedicine, Long> {

    List<GenericMedicine> findByGenericNameContainingIgnoreCase(String genericName);

    List<GenericMedicine> findByBrandNameContainingIgnoreCase(String brandName);

}
