package com.microservice.hotel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "hotel_details")
public class Hotel
{
    @Id
    private String hotelId;
    private String hotelName;
    private String hotelAddress;
    private String hotelPhone;
}
