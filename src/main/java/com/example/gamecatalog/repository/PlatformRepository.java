package com.example.gamecatalog.repository;

import com.example.gamecatalog.entity.Platform;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlatformRepository extends JpaRepository<Platform, Long> {
    // Search platforms by name
    Page<Platform> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
    
    // Search platforms by manufacturer
    Page<Platform> findByManufacturerContainingIgnoreCase(String manufacturer, Pageable pageable);
    
    // Find platforms by generation
    Page<Platform> findByGeneration(Integer generation, Pageable pageable);
    
    // Find platforms by discontinued status
    Page<Platform> findByDiscontinued(Boolean discontinued, Pageable pageable);
}
