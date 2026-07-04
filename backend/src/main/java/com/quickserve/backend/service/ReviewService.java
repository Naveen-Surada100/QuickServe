package com.quickserve.backend.service;

import com.quickserve.backend.entity.Review;
import com.quickserve.backend.entity.Provider;
import com.quickserve.backend.repository.ProviderRepository;
import com.quickserve.backend.repository.ReviewRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProviderRepository providerRepository;

    public Review addReview(Review review) {

        review.setCreatedAt(LocalDateTime.now());

        Review savedReview = reviewRepository.save(review);

        updateProviderRating(
                savedReview.getService().getProvider().getId()
        );

        return savedReview;
    }

    public List<Review> getReviewsByUser(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

    public List<Review> getReviewsByProvider(Long providerId) {
        return reviewRepository.findByServiceProviderId(providerId);
    }

    private void updateProviderRating(Long providerId) {

        Provider provider = providerRepository.findById(providerId)
                .orElseThrow(() ->
                        new RuntimeException("Provider not found"));

        List<Review> reviews =
                reviewRepository.findByServiceProviderId(providerId);

        double average = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);

        provider.setRating(average);

        providerRepository.save(provider);
    }
}