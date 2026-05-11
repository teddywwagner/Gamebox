package com.gamebox.models;

import java.util.List;
import com.gamebox.models.ReviewModel;

public class GameModel {
    private String title;
    private String description;
    private String releaseDate;
    private String genre;
    private String platform;
    private String developer;
    private String publisher;
    private String coverImageUrl;
    private double rating;
    private List<ReviewModel> reviews;

    public GameModel(String title, String description, String releaseDate, String genre, String platform,
                     String developer, String publisher, String coverImageUrl, double rating, List<ReviewModel> reviews) {
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.genre = genre;
        this.platform = platform;
        this.developer = developer;
        this.publisher = publisher;
        this.coverImageUrl = coverImageUrl;
        this.rating = rating;
        this.reviews = reviews;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public String getGenre() {
        return genre;
    }

    public String getPlatform() {
        return platform;
    }

    public String getDeveloper() {
        return developer;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public double getRating() {
        return rating;
    }

    public List<ReviewModel> getReviews() {
        return reviews;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setReviews(List<ReviewModel> reviews) {
        this.reviews = reviews;
    }
}
