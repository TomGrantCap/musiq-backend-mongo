package com.se.reviewsapp.dtos;
import com.se.reviewsapp.entities.Review;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class ReviewMapper {
    public ReviewDto mapToDto(Review review) {

        return new ReviewDto
                (review.getId(),
                review.getPerformanceId(),
                review.getReviewTitle(),
                review.getReviewText(),
                review.getReviewRating());
    }

    public Review mapFromDto(ReviewDto reviewDto) {

        return new Review
                (reviewDto.getId(),
                reviewDto.getPerformanceId(),
                reviewDto.getTitle(),
                reviewDto.getReview(),
                reviewDto.getRating());
    }
}