package com.example.gamecatalog.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "developers")
public class Developer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String location;
    
    private String website;
    
    private Integer foundedYear;
    
    @Column(name = "logo_url")
    private String logoUrl;
    
    @Column(name = "description", length = 1000)
    private String description;
    
    @Column(name = "ceo")
    private String ceo;
    
    @Column(name = "employee_count")
    private Integer employeeCount;
    
    @Column(name = "social_media_links", length = 500)
    private String socialMediaLinks;
    
    @OneToMany(mappedBy = "developer", cascade = CascadeType.ALL)
    private List<Game> games = new ArrayList<>();
    
    // Constructors
    public Developer() {
    }
    
    public Developer(String name, String location, String website, Integer foundedYear) {
        this.name = name;
        this.location = location;
        this.website = website;
        this.foundedYear = foundedYear;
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
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getWebsite() {
        return website;
    }
    
    public void setWebsite(String website) {
        this.website = website;
    }
    
    public Integer getFoundedYear() {
        return foundedYear;
    }
    
    public void setFoundedYear(Integer foundedYear) {
        this.foundedYear = foundedYear;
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
}
