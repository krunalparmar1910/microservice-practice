package com.microservice.user.external;

import com.microservice.user.entity.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface RatingClient {

    @GetMapping("/rating/user/{userId}")
    List<Rating> getRatingsByUserId(@PathVariable("userId") String userId);
}
