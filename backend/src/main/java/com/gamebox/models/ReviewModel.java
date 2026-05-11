package com.gamebox.models;

import com.gamebox.models.GameModel;

public class ReviewModel {
    private String username;
    private String reviewText;
    private int rating;
    private String reviewDate;
    private GameModel game;
    
    public ReviewModel(String username, String reviewText, int rating, String reviewDate, GameModel game) {
        this.username = username;
        this.reviewText = reviewText;
        this.rating = rating;
        this.reviewDate = reviewDate;
        this.game = game;
    }

    public String getUsername() {
        return username;
    }

    public String getReviewText() {
        return reviewText;
    }

    public int getRating() {
        return rating;
    }

    public String getReviewDate() {
        return reviewDate;
    }

    public GameModel getGame() {
        return game;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setReviewDate(String reviewDate) {
        this.reviewDate = reviewDate;
    }

    public void setGame(GameModel game) {
        this.game = game;
    }
}
