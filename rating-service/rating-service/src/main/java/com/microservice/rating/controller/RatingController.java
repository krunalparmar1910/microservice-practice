package com.microservice.rating.controller;

import com.microservice.rating.entity.Rating;
import com.microservice.rating.service.RatingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/rating")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping("/save")
    public ResponseEntity<Rating> saveRating(@RequestBody Rating rating) {
        log.info("POST /rating/save - Request received to save rating for userId={}, hotelId={}", rating.getUserId(), rating.getHotelId());
        Rating savedRating = ratingService.saveRating(rating);
        log.info("POST /rating/save - Rating created with ratingId={}", savedRating.getRatingId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRating);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Rating>> getRatings() {
        log.info("GET /rating/get-all - Request received to fetch all ratings");
        List<Rating> ratings = ratingService.getRatings();
        log.debug("GET /rating/get-all - Returning {} ratings", ratings.size());
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingsByHotelId(@PathVariable String hotelId) {
        log.info("GET /rating/hotel/{} - Request received to fetch ratings for hotel", hotelId);
        List<Rating> ratings = ratingService.getRatingsByHotelId(hotelId);
        log.debug("GET /rating/hotel/{} - Returning {} ratings", hotelId, ratings.size());
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Rating>> getRatingsByUserId(@PathVariable String userId) {
        log.info("GET /rating/user/{} - Request received to fetch ratings for user", userId);
        List<Rating> ratings = ratingService.getRatingsByUserId(userId);
        log.debug("GET /rating/user/{} - Returning {} ratings", userId, ratings.size());
        return ResponseEntity.ok(ratings);
    }
}
