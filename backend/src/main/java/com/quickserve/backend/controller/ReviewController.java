package com.quickserve.backend.controller;

import com.quickserve.backend.entity.Review;
import com.quickserve.backend.service.ReviewService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping
    public String addReview(@Valid @RequestBody Review review) {

        reviewService.addReview(review);

        return "Review added successfully";
    }

    @GetMapping("/user/{userId}")
    public List<Review> getReviewsByUser(@PathVariable Long userId) {

        return reviewService.getReviewsByUser(userId);
    }

    @GetMapping("/provider/{providerId}")
    public List<Review> getReviewsByProvider(@PathVariable Long providerId) {

        return reviewService.getReviewsByProvider(providerId);
    }
}