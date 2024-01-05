package com.se.reviewsapp.controllers;

import com.se.reviewsapp.entities.Review;
import com.se.reviewsapp.repositories.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ReviewController {

    @Autowired
    ReviewRepository reviewRepository;

    @RequestMapping("/")
    String displayString(){
        return ("Homepage accessed");
    }
    @GetMapping("/reviews")
    Iterable<Review> getReviews(){
        return reviewRepository.findAll();
    }

    @PostMapping("/reviews/post")
    Review postReview(@RequestBody Review review){
        return reviewRepository.save(review);

    }
    @PutMapping("/reviews/put")
    Review putReview(@RequestBody Review review){
        return reviewRepository.save(review);
    }

}
