package com.microservice.hotel.impl;

import com.microservice.hotel.entity.Hotel;
import com.microservice.hotel.repository.HotelRepository;
import com.microservice.hotel.service.HotelService;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    @Override
    public Hotel saveHotelDetails(Hotel hotel) {
        String hotelId = UUID.randomUUID().toString();
        hotel.setHotelId(hotelId);
        log.debug("Saving hotel with generated hotelId={}", hotelId);
        Hotel savedHotel = hotelRepository.save(hotel);
        log.info("Hotel saved successfully with hotelId={}", savedHotel.getHotelId());
        return savedHotel;
    }

    @Override
    public Hotel getHotelDetailByHotelId(String hotelId) {
        log.debug("Fetching hotel from repository for hotelId={}", hotelId);
        return hotelRepository.findByHotelId(hotelId).orElseThrow(() -> {
            log.error("Hotel not found with hotelId={}", hotelId);
            return new NotFoundException("Given Hotel id Detail not found");
        });
    }

    @Override
    public List<Hotel> getHotelDetails() {
        log.debug("Fetching all hotels from repository");
        List<Hotel> hotels = hotelRepository.findAll();
        log.debug("Retrieved {} hotels from repository", hotels.size());
        return hotels;
    }

}
