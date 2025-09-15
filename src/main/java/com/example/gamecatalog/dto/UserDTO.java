package com.example.gamecatalog.dto;

import com.example.gamecatalog.entity.User;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String profileImageUrl;
    private String registrationDate;
    private String bio;
    private String location;
    private boolean emailNotifications;
    private boolean darkMode;
    private String language;
    private String privacyLevel;
    private Set<RoleDTO> roles = new HashSet<>();

    public UserDTO() {
    }
    
    public UserDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.profileImageUrl = user.getProfileImageUrl();
        this.bio = user.getBio();
        this.location = user.getLocation();
        this.emailNotifications = user.isEmailNotifications();
        this.darkMode = user.isDarkMode();
        this.language = user.getLanguage();
        this.privacyLevel = user.getPrivacyLevel();
        
        // Format registration date
        if (user.getRegistrationDate() != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
            this.registrationDate = user.getRegistrationDate().format(formatter);
        }
        
        // Convert roles to RoleDTOs
        if (user.getRoles() != null) {
            this.roles = user.getRoles().stream()
                .map(role -> new RoleDTO(role.getId(), role.getName()))
                .collect(Collectors.toSet());
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }
    
    public Set<RoleDTO> getRoles() {
        return roles;
    }
    
    public void setRoles(Set<RoleDTO> roles) {
        this.roles = roles;
    }
    
    public String getBio() {
        return bio;
    }
    
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public boolean isEmailNotifications() {
        return emailNotifications;
    }
    
    public void setEmailNotifications(boolean emailNotifications) {
        this.emailNotifications = emailNotifications;
    }
    
    public boolean isDarkMode() {
        return darkMode;
    }
    
    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public String getPrivacyLevel() {
        return privacyLevel;
    }
    
    public void setPrivacyLevel(String privacyLevel) {
        this.privacyLevel = privacyLevel;
    }
}
