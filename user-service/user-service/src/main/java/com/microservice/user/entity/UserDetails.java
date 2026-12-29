package com.microservice.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "user_details")
@Builder
public class UserDetails {
    @Id
    private String userId;
    private String name;
    private String email;
    private String address;

    @Transient
    private List<Rating> ratings;
}
