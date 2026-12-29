package com.microservice.user.external;

import com.microservice.user.entity.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelClient {

    @GetMapping("/hotels/{hotelId}")
    Hotel getHotelDetailByHotelId(@PathVariable String hotelId);
}
