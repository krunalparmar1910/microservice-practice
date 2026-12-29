package com.microservice.rating.service;

import com.microservice.rating.entity.Rating;

import java.util.List;

public interface RatingService {
    Rating saveRating(Rating rating);

    List<Rating> getRatings();

    List<Rating> getRatingsByHotelId(String hotelId);

    List<Rating> getRatingsByUserId(String userId);
}
