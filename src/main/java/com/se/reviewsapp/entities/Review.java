package com.se.reviewsapp.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Review {

    //@Id
    @Id
    private Long id;
    private String performanceName;
    private String reviewTitle;
    private String reviewText;
    private Long reviewRating;

    public Review(Long id, String performanceName, String reviewTitle, String reviewText, Long reviewRating) {
        this.id = id;
        this.performanceName = performanceName;
        this.reviewTitle = reviewTitle;
        this.reviewText = reviewText;
        this.reviewRating = reviewRating;
    }

    //GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPerformanceName() {
        return performanceName;
    }

    public void setDjName(String performanceName) {
        this.performanceName = performanceName;
    }

    public String getReviewTitle() {
        return reviewTitle;
    }

    public void setReviewTitle(String reviewTitle) {
        this.reviewTitle = reviewTitle;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public Long getReviewRating() {
        return reviewRating;
    }

    public void setReviewRating(Long reviewRating) {
        this.reviewRating = reviewRating;
    }
}

