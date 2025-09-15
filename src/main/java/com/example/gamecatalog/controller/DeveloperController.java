package com.example.gamecatalog.controller;

import com.example.gamecatalog.dto.DeveloperDTO;
import com.example.gamecatalog.dto.PageResponse;
import com.example.gamecatalog.entity.Developer;
import com.example.gamecatalog.repository.DeveloperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/developers")
public class DeveloperController {

    private final DeveloperRepository developerRepository;

    @Autowired
    public DeveloperController(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @GetMapping
    public ResponseEntity<PageResponse<DeveloperDTO>> getAllDevelopers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
            
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Developer> developerPage = developerRepository.findAll(pageable);
        Page<DeveloperDTO> developerDTOPage = developerPage.map(DeveloperDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(developerDTOPage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeveloperDTO> getDeveloperById(@PathVariable Long id) {
        return developerRepository.findById(id)
                .map(DeveloperDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/details")
    public ResponseEntity<DeveloperDTO> getDeveloperDetailsById(@PathVariable Long id) {
        return developerRepository.findById(id)
                .map(developer -> {
                    DeveloperDTO developerDTO = new DeveloperDTO(developer);
                    // Additional processing for detailed view could be added here
                    return ResponseEntity.ok(developerDTO);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/search")
    public ResponseEntity<PageResponse<DeveloperDTO>> searchDevelopers(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Developer> developerPage = developerRepository.findByNameContainingIgnoreCase(keyword, pageable);
        Page<DeveloperDTO> developerDTOPage = developerPage.map(DeveloperDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(developerDTOPage));
    }
}
