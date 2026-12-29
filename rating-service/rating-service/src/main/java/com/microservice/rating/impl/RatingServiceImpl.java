package com.microservice.rating.impl;

import com.microservice.rating.entity.Rating;
import com.microservice.rating.repository.RatingRepository;
import com.microservice.rating.service.RatingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final RatingRepository ratingRepository;

    @Override
    public Rating saveRating(Rating rating) {
        String ratingId = UUID.randomUUID().toString();
        rating.setRatingId(ratingId);
        log.debug("Saving rating with ratingId={}, userId={}, hotelId={}",
                ratingId, rating.getUserId(), rating.getHotelId());
        Rating savedRating = ratingRepository.save(rating);
        log.info("Rating saved successfully with ratingId={}", savedRating.getRatingId());
        return savedRating;
    }

    @Override
    public List<Rating> getRatings() {
        log.debug("Fetching all ratings from repository");
        List<Rating> ratings = ratingRepository.findAll();
        log.debug("Retrieved {} ratings from repository", ratings.size());
        return ratings;
    }

    @Override
    public List<Rating> getRatingsByHotelId(String hotelId) {
        log.debug("Fetching ratings from repository for hotelId={}", hotelId);
        List<Rating> ratings = ratingRepository.findByHotelId(hotelId);
        if (ratings.isEmpty()) {
            log.warn("No ratings found for hotelId={}", hotelId);
        } else {
            log.debug("Retrieved {} ratings for hotelId={}", ratings.size(), hotelId);
        }
        return ratings;
    }

    @Override
    public List<Rating> getRatingsByUserId(String userId) {
        log.debug("Fetching ratings from repository for userId={}", userId);
        List<Rating> ratings = ratingRepository.findByUserId(userId);
        if (ratings.isEmpty()) {
            log.warn("No ratings found for userId={}", userId);
        } else {
            log.debug("Retrieved {} ratings for userId={}", ratings.size(), userId);
        }
        return ratings;
    }
}
