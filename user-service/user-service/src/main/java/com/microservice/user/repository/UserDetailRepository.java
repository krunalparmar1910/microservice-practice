package com.microservice.user.repository;

import com.microservice.user.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDetailRepository extends JpaRepository<UserDetails, String> {
    UserDetails findByUserId(String userId);
}
