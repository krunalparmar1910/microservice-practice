package com.microservice.user.controller;

import com.microservice.user.entity.UserDetails;
import com.microservice.user.service.UserDetailService;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
public class UserDetailController {

    private final UserDetailService userDetailService;

    @PostMapping("/create")
    public ResponseEntity<UserDetails> getUserDetailService(@RequestBody UserDetails userDetails) {
        log.info("POST /users/create - Request received to create user with email={}", userDetails.getEmail());
        UserDetails savedUser = userDetailService.saveUserDetails(userDetails);
        log.info("POST /users/create - User created with userId={}", savedUser.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @GetMapping()
    public ResponseEntity<List<UserDetails>> getUserDetail() {
        log.info("GET /users - Request received to fetch all users");
        List<UserDetails> users = userDetailService.getUserDetail();
        log.debug("GET /users - Returning {} users", users.size());
        return ResponseEntity.ok(users);
    }

    int retryCount = 1;

    @GetMapping("/{userId}")
//    @CircuitBreaker(name = "ratingHotelBreaker")//,fallbackMethod ="ratingHotelFallback")
//    @Retry(name = "ratingHotelService", fallbackMethod = "ratingHotelRetryFallback")
//    @RateLimiter(name = "userRateLimiter",fallbackMethod = "userRateLimiterFallback")
    @Bulkhead(name = "userBulkHead")//,fallbackMethod = "userBulkHeadFallback")
    public ResponseEntity<UserDetails> getUserDetail(@PathVariable String userId) throws InterruptedException {
//        retryCount++;
//        log.info("retry Count is {}", retryCount);
        log.info("GET /users/{} - Request received to fetch user details", userId);
        Thread.sleep(5000);
        UserDetails userDetails = userDetailService.getUserDetailByUserId(userId);
        if (userDetails == null) {
            log.warn("GET /users/{} - User not found", userId);
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userDetails);
    }

    public ResponseEntity<UserDetails> ratingHotelFallback(String userId, Exception ex) {
        log.error("ratingHotelFallback triggered for userId={}, ex={}", userId, ex.getMessage(), ex);
        UserDetails fallbackUser = buildFallbackUser(userId);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(fallbackUser);
    }

    public ResponseEntity<UserDetails> ratingHotelRetryFallback(String userId, Exception ex) {
        log.error("ratingHotelRetryFallback triggered for userId={}, ex={}", userId, ex.getMessage(), ex);
        UserDetails fallbackUser = buildFallbackUser(userId);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(fallbackUser);
    }

    public ResponseEntity<UserDetails> userRateLimiterFallback(String userId, Exception ex) {
        log.warn("userRateLimiterFallback triggered for userId={}, ex={}", userId, ex.getMessage());
        UserDetails fallbackUser = buildFallbackUser(userId);
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(fallbackUser);
    }

    public ResponseEntity<UserDetails> userBulkHeadFallback(String userId, Exception ex) {
        log.warn("userBulkHeadFallback triggered for userId={}, ex={}", userId, ex.getMessage());
        UserDetails fallbackUser = buildFallbackUser(userId);
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(fallbackUser);
    }

    private UserDetails buildFallbackUser(String userId) {
        return UserDetails.builder()
                .name("FALLBACK USER NAME")
                .email("FALLBACK USER EMAIL")
                .address("FALLBACK USER ADDRESS")
                .userId(userId)
                .build();
    }
}
