package com.example.gamecatalog.controller;

import com.example.gamecatalog.dto.PageResponse;
import com.example.gamecatalog.dto.PlatformDTO;
import com.example.gamecatalog.entity.Platform;
import com.example.gamecatalog.repository.PlatformRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/platforms")
public class PlatformController {

    private final PlatformRepository platformRepository;
    
    @Autowired
    public PlatformController(PlatformRepository platformRepository) {
        this.platformRepository = platformRepository;
    }

    @GetMapping
    public ResponseEntity<PageResponse<PlatformDTO>> getAllPlatforms(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Platform> platformPage = platformRepository.findAll(pageable);
        Page<PlatformDTO> platformDTOPage = platformPage.map(PlatformDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(platformDTOPage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatformDTO> getPlatformById(@PathVariable Long id) {
        return platformRepository.findById(id)
                .map(PlatformDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/details")
    public ResponseEntity<PlatformDTO> getPlatformDetailsById(@PathVariable Long id) {
        return platformRepository.findById(id)
                .map(platform -> {
                    PlatformDTO platformDTO = new PlatformDTO(platform);
                    // Additional processing for detailed view could be added here
                    return ResponseEntity.ok(platformDTO);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/search")
    public ResponseEntity<PageResponse<PlatformDTO>> searchPlatforms(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Platform> platformPage = platformRepository.findByNameContainingIgnoreCase(keyword, pageable);
        Page<PlatformDTO> platformDTOPage = platformPage.map(PlatformDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(platformDTOPage));
    }
    
    @GetMapping("/manufacturer")
    public ResponseEntity<PageResponse<PlatformDTO>> getPlatformsByManufacturer(
            @RequestParam String manufacturer,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Platform> platformPage = platformRepository.findByManufacturerContainingIgnoreCase(manufacturer, pageable);
        Page<PlatformDTO> platformDTOPage = platformPage.map(PlatformDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(platformDTOPage));
    }
    
    @GetMapping("/generation")
    public ResponseEntity<PageResponse<PlatformDTO>> getPlatformsByGeneration(
            @RequestParam Integer generation,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Platform> platformPage = platformRepository.findByGeneration(generation, pageable);
        Page<PlatformDTO> platformDTOPage = platformPage.map(PlatformDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(platformDTOPage));
    }
    
    @GetMapping("/discontinued")
    public ResponseEntity<PageResponse<PlatformDTO>> getDiscontinuedPlatforms(
            @RequestParam Boolean discontinued,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Platform> platformPage = platformRepository.findByDiscontinued(discontinued, pageable);
        Page<PlatformDTO> platformDTOPage = platformPage.map(PlatformDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(platformDTOPage));
    }
}
