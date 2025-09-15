package com.example.gamecatalog.controller;

import com.example.gamecatalog.dto.UserProfileDTO;
import com.example.gamecatalog.entity.User;
import com.example.gamecatalog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/profile")
public class UserProfileController {

    private final UserRepository userRepository;
    private final String uploadDir = "uploads/profile-images/";

    @Autowired
    public UserProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
        
        // Create upload directory if it doesn't exist
        try {
            Files.createDirectories(Paths.get(uploadDir));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @GetMapping
    public ResponseEntity<UserProfileDTO> getCurrentUserProfile() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> ResponseEntity.ok(new UserProfileDTO(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserProfileDTO> getUserProfile(@PathVariable Long userId) {
        return userRepository.findById(userId)
                .map(user -> ResponseEntity.ok(new UserProfileDTO(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<UserProfileDTO> updateUserProfile(@RequestBody UserProfileDTO profileDTO) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> {
                    // Update only profile-related fields
                    if (profileDTO.getFirstName() != null) {
                        user.setFirstName(profileDTO.getFirstName());
                    }
                    if (profileDTO.getLastName() != null) {
                        user.setLastName(profileDTO.getLastName());
                    }
                    if (profileDTO.getBio() != null) {
                        user.setBio(profileDTO.getBio());
                    }
                    if (profileDTO.getLocation() != null) {
                        user.setLocation(profileDTO.getLocation());
                    }
                    
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(new UserProfileDTO(updatedUser));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/upload-image")
    public ResponseEntity<UserProfileDTO> uploadProfileImage(@RequestParam("file") MultipartFile file) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .<ResponseEntity<UserProfileDTO>>map(user -> {
                    try {
                        // Generate unique filename
                        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                        Path filePath = Paths.get(uploadDir + filename);
                        
                        // Save file
                        Files.write(filePath, file.getBytes());
                        
                        // Update user profile image URL
                        user.setProfileImageUrl("/api/profile/images/" + filename);
                        User updatedUser = userRepository.save(user);
                        
                        UserProfileDTO profileDTO = new UserProfileDTO(updatedUser);
                        return ResponseEntity.ok(profileDTO);
                    } catch (IOException e) {
                        e.printStackTrace();
                        return ResponseEntity.<UserProfileDTO>internalServerError().build();
                    }
                })
                .orElse(ResponseEntity.<UserProfileDTO>notFound().build());
    }
}
