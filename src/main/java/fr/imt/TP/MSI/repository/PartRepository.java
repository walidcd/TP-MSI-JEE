package fr.imt.TP.MSI.repository;

import fr.imt.TP.MSI.Entities.PartEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface PartRepository extends JpaRepository<PartEntity, Long> {
    PartEntity findFirstByName(String name);


    // Convenience search: by name or supplierCode containing q (case-insensitive)
    List<PartEntity> findByNameContainingIgnoreCaseOrSupplierCodeContainingIgnoreCase(String name, String supplierCode);


    Page<PartEntity> findAll(Pageable page);
}