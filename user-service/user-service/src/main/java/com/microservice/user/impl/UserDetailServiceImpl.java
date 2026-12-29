package com.microservice.user.impl;

import com.microservice.user.entity.Hotel;
import com.microservice.user.entity.Rating;
import com.microservice.user.entity.UserDetails;
import com.microservice.user.external.HotelClient;
import com.microservice.user.external.RatingClient;
import com.microservice.user.repository.UserDetailRepository;
import com.microservice.user.service.UserDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailService {

//    private final RestClient restClient;

    private final HotelClient hotelClient;

    private final RatingClient ratingClient;

    private final UserDetailRepository userDetailRepository;

//    public UserDetailServiceImpl(RestClient restClient, UserDetailRepository userDetailRepository) {
//        this.restClient = restClient;
//        this.userDetailRepository = userDetailRepository;
//    }

    @Override
    public UserDetails saveUserDetails(UserDetails userDetails) {
        String userId = UUID.randomUUID().toString();
        userDetails.setUserId(userId);
        log.debug("Saving user with generated userId={}", userId);
        UserDetails savedUser = userDetailRepository.save(userDetails);
        log.info("User saved successfully with userId={}", savedUser.getUserId());
        return savedUser;
    }

    @Override
    public List<UserDetails> getUserDetail() {
        log.debug("Fetching all users from repository");
        List<UserDetails> users = userDetailRepository.findAll();
        log.debug("Retrieved {} users from repository", users.size());
        return users;
    }

    @Override
    public UserDetails getUserDetailByUserId(String userId) {
        log.debug("Fetching user details from repository for userId={}", userId);
        UserDetails userDetails = userDetailRepository.findByUserId(userId);
        if (userDetails == null) {
            log.warn("User not found in repository for userId={}", userId);
            return null;
        }

        // 1. Get all ratings given by this user (a list)
        log.debug("Calling RATING-SERVICE to fetch ratings for userId={}", userDetails.getUserId());
        List<Rating> ratings = ratingClient.getRatingsByUserId(userDetails.getUserId());
        log.debug("Received {} ratings for userId={}", ratings != null ? ratings.size() : 0, userId);
        userDetails.setRatings(ratings);

        // 2. For each rating, get the hotel
        if (ratings != null) {
            for (Rating rating : ratings) {
                log.debug("Calling HOTEL-SERVICE for hotelId={}", rating.getHotelId());
                Hotel hotel = hotelClient.getHotelDetailByHotelId(rating.getHotelId());
                rating.setHotel(hotel);
            }
        }
        log.info("Successfully assembled user details with ratings and hotels for userId={}", userId);
        return userDetails;
    }


}
