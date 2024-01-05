package com.se.reviewsapp.repositories;

import java.util.Collection;
import com.se.reviewsapp.entities.Review;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReviewRepository extends MongoRepository<Review, Long> {

    Collection<Review> findReviewsByReviewRatingGreaterThan(long rating);

    Collection<Review> findReviewsByReviewRatingLessThan(long rating);

    Collection<Review> findReviewsByReviewTitleIgnoreCase(String query);

    Collection<Review> findReviewsByPerformanceNameIgnoreCase(String query);

    Collection<Review> findReviewsByPerformanceNameIgnoreCaseAndReviewTitleIgnoreCase(String name, String title);
}
