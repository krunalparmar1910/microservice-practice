package com.microservice.hotel.controller;

import com.microservice.hotel.entity.Hotel;
import com.microservice.hotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @PostMapping("/save")
    public ResponseEntity<Hotel> saveHotelDetails(@RequestBody Hotel hotel) {
        log.info("POST /hotels/save - Request received to save hotel name={}", hotel != null ? hotel.getHotelName() : null);
        Hotel savedHotel = hotelService.saveHotelDetails(hotel);
        log.info("POST /hotels/save - Hotel created with hotelId={}", savedHotel.getHotelId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedHotel);
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<Hotel>> getHotelDetails() {
        log.info("GET /hotels/get-all - Request received to fetch all hotels");
        List<Hotel> hotels = hotelService.getHotelDetails();
        log.debug("GET /hotels/get-all - Returning {} hotels", hotels.size());
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotelDetailByHotelId(@PathVariable String hotelId) {
        log.info("GET /hotels/{} - Request received to fetch hotel details", hotelId);
        Hotel hotel = hotelService.getHotelDetailByHotelId(hotelId);
        return ResponseEntity.ok(hotel);
    }
}
