package com.example.gamecatalog.repository;

import com.example.gamecatalog.entity.Developer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeveloperRepository extends JpaRepository<Developer, Long> {
    // Search developers by name
    Page<Developer> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
    
    // Search developers by location
    Page<Developer> findByLocationContainingIgnoreCase(String location, Pageable pageable);
}
