package com.example.gamecatalog.dto;

import com.example.gamecatalog.entity.Game;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GameDTO {
    private Long id;
    private String title;
    private String description;
    private String releaseDate;
    private String imageUrl;
    private DeveloperDTO developer;
    private PlatformDTO platform;
    private List<GenreDTO> genres = new ArrayList<>();
    private List<ReviewDTO> reviews = new ArrayList<>();
    private double avgRating;
    private int reviewCount;
    private Double price;
    private String esrbRating;
    private boolean multiplayer;
    private String systemRequirements;
    private String trailerUrl;
    private String publisher;

    public GameDTO() {
    }

    public GameDTO(Game game) {
        this.id = game.getId();
        this.title = game.getTitle();
        this.description = game.getDescription();
        this.releaseDate = game.getReleaseDate() != null ? game.getReleaseDate().toString() : null;
        this.imageUrl = game.getImageUrl();
        
        if (game.getDeveloper() != null) {
            this.developer = new DeveloperDTO();
            this.developer.setId(game.getDeveloper().getId());
            this.developer.setName(game.getDeveloper().getName());
        }
        
        if (game.getPlatform() != null) {
            this.platform = new PlatformDTO();
            this.platform.setId(game.getPlatform().getId());
            this.platform.setName(game.getPlatform().getName());
        }
        
        if (game.getGenres() != null) {
            this.genres = game.getGenres().stream()
                .map(GenreDTO::new)
                .collect(Collectors.toList());
        }
        
        this.price = game.getPrice();
        this.avgRating = game.getRating();
        this.reviewCount = 0; // Default value
        this.multiplayer = game.isMultiplayer();
        this.esrbRating = game.getEsrbRating();
        this.systemRequirements = game.getSystemRequirements();
        this.trailerUrl = game.getTrailerUrl();
        this.publisher = game.getPublisher();
    }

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

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public DeveloperDTO getDeveloper() {
        return developer;
    }

    public void setDeveloper(DeveloperDTO developer) {
        this.developer = developer;
    }

    public PlatformDTO getPlatform() {
        return platform;
    }

    public void setPlatform(PlatformDTO platform) {
        this.platform = platform;
    }

    public List<GenreDTO> getGenres() {
        return genres;
    }

    public void setGenres(List<GenreDTO> genres) {
        this.genres = genres;
    }

    public List<ReviewDTO> getReviews() {
        return reviews;
    }

    public void setReviews(List<ReviewDTO> reviews) {
        this.reviews = reviews;
    }

    public double getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(double avgRating) {
        this.avgRating = avgRating;
    }

    public int getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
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
