package com.example.gamecatalog.dto;

import com.example.gamecatalog.entity.Platform;
import com.example.gamecatalog.entity.Game;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlatformDTO {
    private Long id;
    private String name;
    private String description;
    private Integer releaseYear;
    private String manufacturer;
    private String logoUrl;
    private String technicalSpecs;
    private Boolean discontinued;
    private Integer generation;
    private List<GameDTO> topGames;

    public PlatformDTO() {
    }

    public PlatformDTO(Platform platform) {
        if (platform != null) {
            this.id = platform.getId();
            this.name = platform.getName();
            this.description = platform.getDescription();
            // Convert String to Integer if possible
            try {
                if (platform.getReleaseYear() != null) {
                    this.releaseYear = Integer.parseInt(platform.getReleaseYear());
                }
            } catch (NumberFormatException e) {
                this.releaseYear = null;
            }
            this.manufacturer = platform.getManufacturer();
            this.logoUrl = platform.getLogoUrl();
            this.technicalSpecs = platform.getTechnicalSpecs();
            this.discontinued = platform.getDiscontinued();
            this.generation = platform.getGeneration();
            
            // Get top 5 games by rating
            if (platform.getGames() != null && !platform.getGames().isEmpty()) {
                this.topGames = platform.getGames().stream()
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

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }
    
    public String getTechnicalSpecs() {
        return technicalSpecs;
    }
    
    public void setTechnicalSpecs(String technicalSpecs) {
        this.technicalSpecs = technicalSpecs;
    }
    
    public Boolean getDiscontinued() {
        return discontinued;
    }
    
    public void setDiscontinued(Boolean discontinued) {
        this.discontinued = discontinued;
    }
    
    public Integer getGeneration() {
        return generation;
    }
    
    public void setGeneration(Integer generation) {
        this.generation = generation;
    }
    
    public List<GameDTO> getTopGames() {
        return topGames;
    }
    
    public void setTopGames(List<GameDTO> topGames) {
        this.topGames = topGames;
    }
}
