package com.se.reviewsapp.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;

public class ReviewDto {

    //DECLARATIONS AND VALIDATION

    @Id
    @NotNull(message = "ID cannot be null.")
    private Long id;

    @NotBlank(message = "DJ name cannot be blank.")
    private String performanceName;

    @NotBlank(message = "Review title cannot be blank.")
    private String title;

    @NotBlank(message = "Review text cannot be blank.")
    private String review;

    @Min(value = 0, message = "Rating cannot be lower than 0.")
    @Max(value = 10, message = "Rating cannot be higher than 10.")
    @NotNull(message = "Score cannot be null")
    private Long rating;

    //CONSTRUCTOR
    public ReviewDto(Long id, String performanceName, String title, String review, Long rating) {
        this.id = id;
        this.performanceName = performanceName;
        this.title = title;
        this.review = review;
        this.rating = rating;
    }

    //GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getPerformanceName() {
        return performanceName;
    }

    public void setDjName(String djName) {
        this.performanceName = djName;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String reviewText) {
        this.review = reviewText;
    }

    public Long getRating() {
        return rating;
    }

    public void setRating(Long rating) {
        this.rating = rating;
    }
}

