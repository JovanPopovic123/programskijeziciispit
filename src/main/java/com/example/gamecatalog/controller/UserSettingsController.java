package com.example.gamecatalog.controller;

import com.example.gamecatalog.dto.UserSettingsDTO;
import com.example.gamecatalog.entity.User;
import com.example.gamecatalog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
public class UserSettingsController {

    private final UserRepository userRepository;

    @Autowired
    public UserSettingsController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<UserSettingsDTO> getUserSettings() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> ResponseEntity.ok(new UserSettingsDTO(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<UserSettingsDTO> updateUserSettings(@RequestBody UserSettingsDTO settingsDTO) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> {
                    // Update settings fields
                    user.setEmailNotifications(settingsDTO.isEmailNotifications());
                    user.setDarkMode(settingsDTO.isDarkMode());
                    
                    if (settingsDTO.getLanguage() != null) {
                        user.setLanguage(settingsDTO.getLanguage());
                    }
                    
                    if (settingsDTO.getPrivacyLevel() != null) {
                        user.setPrivacyLevel(settingsDTO.getPrivacyLevel());
                    }
                    
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(new UserSettingsDTO(updatedUser));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/email-notifications")
    public ResponseEntity<UserSettingsDTO> toggleEmailNotifications(@RequestParam boolean enabled) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> {
                    user.setEmailNotifications(enabled);
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(new UserSettingsDTO(updatedUser));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/dark-mode")
    public ResponseEntity<UserSettingsDTO> toggleDarkMode(@RequestParam boolean enabled) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> {
                    user.setDarkMode(enabled);
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(new UserSettingsDTO(updatedUser));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/language")
    public ResponseEntity<UserSettingsDTO> changeLanguage(@RequestParam String language) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> {
                    user.setLanguage(language);
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(new UserSettingsDTO(updatedUser));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/privacy")
    public ResponseEntity<UserSettingsDTO> changePrivacyLevel(@RequestParam String privacyLevel) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        
        return userRepository.findByUsername(username)
                .map(user -> {
                    user.setPrivacyLevel(privacyLevel);
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(new UserSettingsDTO(updatedUser));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
