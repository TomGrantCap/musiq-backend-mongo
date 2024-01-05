package com.se.reviewsapp.services;

import com.se.reviewsapp.dtos.ReviewDto;
import com.se.reviewsapp.dtos.ReviewMapper;
import com.se.reviewsapp.entities.Review;
import com.se.reviewsapp.repositories.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    final ReviewRepository reviewRepository;
    final ReviewMapper reviewMapper;

    //CONSTRUCTOR
    public ReviewService(ReviewRepository reviewRepository, ReviewMapper reviewMapper) {
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
    }

    //SAVE
    public ReviewDto save(ReviewDto reviewDto){
        Review review = reviewMapper.mapFromDto(reviewDto);
        return reviewMapper.mapToDto(reviewRepository.save(review));
    }

    //DELETE BY ID
    public void deleteById(Long id){
        reviewRepository.deleteById(id);
    }

    //FIND ALL
    public Iterable<ReviewDto> findAll(){
        return reviewRepository.findAll()
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY ID
    public Optional<ReviewDto> findById(Long id){
        return reviewRepository.findById(id).map(reviewMapper::mapToDto);
    }

    //FIND BY RATING HIGHER THAN
    public Iterable<ReviewDto> findByRatingGreaterThan(Long rating){
        return reviewRepository.findReviewsByReviewRatingGreaterThan(rating)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY RATING LESS THAN
    public Iterable<ReviewDto> findByRatingLessThan(Long rating){
        return reviewRepository.findReviewsByReviewRatingLessThan(rating)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }
    //FIND BY PERFORMANCE AND TITLE
    public Iterable<ReviewDto> findByPerformanceAndTitle(String performanceName, String title){
        return reviewRepository.findReviewsByPerformanceNameIgnoreCaseAndReviewTitleIgnoreCase(performanceName, title)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY PERFORMANCE
    public Iterable<ReviewDto> findByPerformance(String performanceName){
        return reviewRepository.findReviewsByPerformanceNameIgnoreCase(performanceName)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY TITLE
    public Iterable<ReviewDto> findByTitle(String title){
        return reviewRepository.findReviewsByReviewTitleIgnoreCase(title)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }



}

