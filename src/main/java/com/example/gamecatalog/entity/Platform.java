package com.example.gamecatalog.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "platforms")
public class Platform {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String manufacturer;
    
    private String releaseYear;
    
    @Column(name = "logo_url")
    private String logoUrl;
    
    @Column(name = "description", length = 1000)
    private String description;
    
    @Column(name = "technical_specs", length = 1000)
    private String technicalSpecs;
    
    @Column(name = "discontinued")
    private Boolean discontinued = false;
    
    @Column(name = "generation")
    private Integer generation;
    
    @OneToMany(mappedBy = "platform", cascade = CascadeType.ALL)
    private List<Game> games = new ArrayList<>();
    
    // Constructors
    public Platform() {
    }
    
    public Platform(String name, String manufacturer, String releaseYear) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.releaseYear = releaseYear;
    }
    
    // Getters and Setters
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
    
    public String getManufacturer() {
        return manufacturer;
    }
    
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    
    public String getReleaseYear() {
        return releaseYear;
    }
    
    public void setReleaseYear(String releaseYear) {
        this.releaseYear = releaseYear;
    }
    
    public List<Game> getGames() {
        return games;
    }
    
    public void setGames(List<Game> games) {
        this.games = games;
    }
    
    public String getLogoUrl() {
        return logoUrl;
    }
    
    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
}
