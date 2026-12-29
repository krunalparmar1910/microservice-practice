package com.microservice.hotel.repository;

import com.microservice.hotel.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel,String> {
    Optional<Hotel> findByHotelId(String hotelId);
}
