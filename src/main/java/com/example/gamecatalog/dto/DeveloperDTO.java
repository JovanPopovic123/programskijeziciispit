package com.example.gamecatalog.dto;

import com.example.gamecatalog.entity.Developer;
import com.example.gamecatalog.entity.Game;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DeveloperDTO {
    private Long id;
    private String name;
    private String description;
    private Integer foundedYear;
    private String websiteUrl;
    private String logoUrl;
    private String location;
    private String ceo;
    private Integer employeeCount;
    private String socialMediaLinks;
    private List<GameDTO> topGames;

    public DeveloperDTO() {
    }

    public DeveloperDTO(Developer developer) {
        if (developer != null) {
            this.id = developer.getId();
            this.name = developer.getName();
            this.description = developer.getDescription();
            this.foundedYear = developer.getFoundedYear();
            this.websiteUrl = developer.getWebsite();
            this.logoUrl = developer.getLogoUrl();
            this.location = developer.getLocation();
            this.ceo = developer.getCeo();
            this.employeeCount = developer.getEmployeeCount();
            this.socialMediaLinks = developer.getSocialMediaLinks();
            
            // Get top 5 games by rating
            if (developer.getGames() != null && !developer.getGames().isEmpty()) {
                this.topGames = developer.getGames().stream()
                    .sorted(Comparator.comparing(Game::getRating).reversed())
                    .limit(5)
                    .map(GameDTO::new)
                    .collect(Collectors.toList());
            } else {
                this.topGames = new ArrayList<>();
            }
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(Integer foundedYear) {
        this.foundedYear = foundedYear;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getCeo() {
        return ceo;
    }
    
    public void setCeo(String ceo) {
        this.ceo = ceo;
    }
    
    public Integer getEmployeeCount() {
        return employeeCount;
    }
    
    public void setEmployeeCount(Integer employeeCount) {
        this.employeeCount = employeeCount;
    }
    
    public String getSocialMediaLinks() {
        return socialMediaLinks;
    }
    
    public void setSocialMediaLinks(String socialMediaLinks) {
        this.socialMediaLinks = socialMediaLinks;
    }
    
    public List<GameDTO> getTopGames() {
        return topGames;
    }
    
    public void setTopGames(List<GameDTO> topGames) {
        this.topGames = topGames;
    }
}
