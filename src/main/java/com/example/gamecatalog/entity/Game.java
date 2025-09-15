package com.example.gamecatalog.entity;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "games")
public class Game {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    private LocalDate releaseDate;
    
    @ManyToOne
    @JoinColumn(name = "developer_id")
    private Developer developer;
    
    @ManyToOne
    @JoinColumn(name = "platform_id")
    private Platform platform;
    
    @ManyToMany
    @JoinTable(
        name = "game_genres",
        joinColumns = @JoinColumn(name = "game_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();
    
    private double price;
    
    private String imageUrl;
    
    private double rating;
    
    @Column(name = "esrb_rating")
    private String esrbRating;
    
    @Column(name = "multiplayer")
    private boolean multiplayer = false;
    
    @Column(name = "system_requirements", length = 1000)
    private String systemRequirements;
    
    @Column(name = "trailer_url")
    private String trailerUrl;
    
    @Column(name = "publisher")
    private String publisher;
    
    // Constructors
    public Game() {
    }
    
    public Game(String title, String description, LocalDate releaseDate, Developer developer, 
                Platform platform, double price, String imageUrl, double rating) {
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.developer = developer;
        this.platform = platform;
        this.price = price;
        this.imageUrl = imageUrl;
        this.rating = rating;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getReleaseDate() {
        return releaseDate;
    }
    
    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
    
    public Developer getDeveloper() {
        return developer;
    }
    
    public void setDeveloper(Developer developer) {
        this.developer = developer;
    }
    
    public Platform getPlatform() {
        return platform;
    }
    
    public void setPlatform(Platform platform) {
        this.platform = platform;
    }
    
    public Set<Genre> getGenres() {
        return genres;
    }
    
    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public double getRating() {
        return rating;
    }
    
    public void setRating(double rating) {
        this.rating = rating;
    }
    
    public String getEsrbRating() {
        return esrbRating;
    }
    
    public void setEsrbRating(String esrbRating) {
        this.esrbRating = esrbRating;
    }
    
    public boolean isMultiplayer() {
        return multiplayer;
    }
    
    public void setMultiplayer(boolean multiplayer) {
        this.multiplayer = multiplayer;
    }
    
    public String getSystemRequirements() {
        return systemRequirements;
    }
    
    public void setSystemRequirements(String systemRequirements) {
        this.systemRequirements = systemRequirements;
    }
    
    public String getTrailerUrl() {
        return trailerUrl;
    }
    
    public void setTrailerUrl(String trailerUrl) {
        this.trailerUrl = trailerUrl;
    }
    
    public String getPublisher() {
        return publisher;
    }
    
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
