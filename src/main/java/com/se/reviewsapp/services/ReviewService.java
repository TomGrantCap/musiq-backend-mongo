package com.se.reviewsapp.services;

import com.se.reviewsapp.dtos.PerformanceDTO;
import com.se.reviewsapp.dtos.ReviewDto;
import com.se.reviewsapp.dtos.ReviewMapper;

import com.se.reviewsapp.exceptions.ReviewServiceException;
import com.se.reviewsapp.repositories.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


import java.util.stream.Collectors;

@Service
public class ReviewService {

    @Autowired
    WebClient webClient;
    final ReviewRepository reviewRepository;
    final ReviewMapper reviewMapper;

    //CONSTRUCTOR
    public ReviewService(ReviewRepository reviewRepository, ReviewMapper reviewMapper) {
        this.reviewRepository = reviewRepository;
        this.reviewMapper = reviewMapper;
    }

    //SAVE
    public ReviewDto save(ReviewDto reviewDto){


        webClient.get()
                .uri("/performances/getbyid/" + reviewDto.getPerformanceId())
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> {
                    throw new ReviewServiceException("Error: no performance found with ID "
                            + reviewDto.getPerformanceId());
                })
                .bodyToMono(PerformanceDTO.class)
                .block();

        return reviewMapper.mapToDto(reviewRepository.save(reviewMapper.mapFromDto(reviewDto)));
    }

    //DELETE BY ID
    public void deleteById(String id){
        if (reviewRepository.findReviewById(id).isPresent()) {
        reviewRepository.deleteReviewById(id);
        }
        else throw new ReviewServiceException("No review with ID "+ " found.");
    }

    public void deleteByPerformanceId(Long id){
        if (reviewRepository.findReviewsByPerformanceId(id).iterator().hasNext())
        reviewRepository.deleteReviewsByPerformanceId(id);
    }

    //FIND ALL
    public Iterable<ReviewDto> findAll(){
        return reviewRepository.findAll()
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY ID
    public ReviewDto findById(String id){
        if (reviewRepository.findReviewById(id).isPresent()) {
            return reviewMapper.mapToDto(reviewRepository.findReviewById(id).get());
        }
        else throw new ReviewServiceException("No review with ID " + id + " found.");
    }

    //FIND BY PERFORMANCE ID
    public Iterable<ReviewDto> findByPerformanceId(Long id){
        return reviewRepository.findReviewsByPerformanceId(id)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY RATING HIGHER THAN
    public Iterable<ReviewDto> findByRatingGreaterThanEqual(Long rating){
        return reviewRepository.findReviewsByReviewRatingGreaterThanEqual(rating)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY RATING LESS THAN
    public Iterable<ReviewDto> findByRatingLessThanEqual(Long rating){
        return reviewRepository.findReviewsByReviewRatingLessThanEqual(rating)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }

    //FIND BY TITLE
    public Iterable<ReviewDto> findByTitle(String title){
        return reviewRepository.findReviewsByReviewTitleContainsIgnoreCase(title)
                .stream()
                .map(reviewMapper::mapToDto)
                .collect(Collectors.toList());
    }



}

