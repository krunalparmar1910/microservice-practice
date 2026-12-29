package com.microservice.rating.entity;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hotel
{
    private String hotelId;
    private String hotelName;
    private String hotelAddress;
    private String hotelPhone;
}
