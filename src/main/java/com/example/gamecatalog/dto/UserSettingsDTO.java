package com.example.gamecatalog.dto;

import com.example.gamecatalog.entity.User;

public class UserSettingsDTO {
    private Long id;
    private boolean emailNotifications;
    private boolean darkMode;
    private String language;
    private String privacyLevel;

    public UserSettingsDTO() {
    }
    
    public UserSettingsDTO(User user) {
        this.id = user.getId();
        this.emailNotifications = user.isEmailNotifications();
        this.darkMode = user.isDarkMode();
        this.language = user.getLanguage();
        this.privacyLevel = user.getPrivacyLevel();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
