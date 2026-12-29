package com.microservice.hotel.service;

import com.microservice.hotel.entity.Hotel;

import java.util.List;

public interface HotelService {
    Hotel saveHotelDetails(Hotel hotel);

    Hotel getHotelDetailByHotelId(String hotelId);

    List<Hotel> getHotelDetails();
}
