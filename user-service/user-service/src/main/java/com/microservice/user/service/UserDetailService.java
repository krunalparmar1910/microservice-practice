package com.microservice.user.service;

import com.microservice.user.entity.UserDetails;

import java.util.List;

public interface UserDetailService {
    UserDetails saveUserDetails(UserDetails userDetails);

    List<UserDetails> getUserDetail();

    UserDetails getUserDetailByUserId(String userId);
}
