package com.se.reviewsapp.repositories;

import com.se.reviewsapp.entities.Review;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ReviewRepository extends MongoRepository<Review, Long> {
}
