package com.airBnb.airBnbApp.service;

import com.airBnb.airBnbApp.dto.ProfileUpdateRequestDto;
import com.airBnb.airBnbApp.dto.UserDto;
import com.airBnb.airBnbApp.entity.User;

public interface UserService {
    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();

}
