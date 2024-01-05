package com.se.reviewsapp.controllers;

import com.se.reviewsapp.dtos.ReviewDto;
import com.se.reviewsapp.exceptions.ReviewServiceException;
import com.se.reviewsapp.services.ReviewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class ReviewController {
    final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @RequestMapping("/")
    String displayString(){
        return ("Homepage accessed");
    }

    //GET
    @GetMapping("/reviews")
    Iterable<ReviewDto> getReviews(){
        return reviewService.findAll();
    }

    //POST
    @PostMapping("/reviews/post")
    ReviewDto postReview(@Valid @RequestBody ReviewDto reviewDto){
        return reviewService.save(reviewDto);
    }

    //PUT
    @PutMapping("/reviews/put")
    ReviewDto putReview(@Valid @RequestBody ReviewDto reviewDto){
        return reviewService.save(reviewDto);
    }

    //DELETE
    @DeleteMapping("/reviews/delete/{id}")
    void deleteReview(@PathVariable Long id){
        if (reviewService.findById(id).isPresent()){
            reviewService.deleteById(id);
        }
        else{
            throw new ReviewServiceException("Review with this ID not found.");
        }

    }

    //SEARCH FUNCTIONS

    //GET BY ID
    @GetMapping("/reviews/getbyid/{id}")
    Optional<ReviewDto> getById(@PathVariable Long id){
        return reviewService.findById(id);
    }

    //GET BY SCORE IF HIGHER THAN X
    @GetMapping("/reviews/findbyratinggreaterthan/{rating}")
    Iterable<ReviewDto> findByRatingGreaterThan(@PathVariable Long rating){
        return reviewService.findByRatingGreaterThan(rating);
    }

    //GET BY SCORE IF LOWER THAN X
    @GetMapping("/reviews/findbyratinglessthan/{rating}")
    Iterable<ReviewDto> findByRatingLessThan(@PathVariable Long rating){
        return reviewService.findByRatingLessThan(rating);
    }

    //GET BY PERFORMANCE NAME AND/OR REVIEW TITLE
    @GetMapping("/reviews/search")
    Iterable<ReviewDto> getByQuery (@RequestParam(value = "performance", required = false) String performance,
                                    @RequestParam(value = "title", required = false) String title) {
        if (performance != null && title != null){
            return reviewService.findByPerformanceAndTitle(performance, title);
        }
        else if (performance != null){
            return reviewService.findByPerformance(performance);
        }
        else if (title != null){
            return reviewService.findByTitle(title);
        }
        else throw new RuntimeException("Review not found.");
    }

}
