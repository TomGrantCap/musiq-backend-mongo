package com.se.reviewsapp.dtos;
import com.se.reviewsapp.entities.Review;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class ReviewMapper {
    public ReviewDto mapToDto(Review review) {

        return new ReviewDto
                (review.getId(),
                review.getPerformanceName(),
                review.getReviewTitle(),
                review.getReviewText(),
                review.getReviewRating());
    }

    public Review mapFromDto(ReviewDto reviewDto) {

        return new Review
                (reviewDto.getId(),
                reviewDto.getPerformanceName(),
                reviewDto.getTitle(),
                reviewDto.getReview(),
                reviewDto.getRating());
    }
}