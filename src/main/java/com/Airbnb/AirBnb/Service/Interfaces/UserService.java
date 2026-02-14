package com.Airbnb.AirBnb.Service.Interfaces;

import com.Airbnb.AirBnb.Dto.ProfileUpdateRequestDTO;
import com.Airbnb.AirBnb.Dto.UserDTO;
import com.Airbnb.AirBnb.Entities.UserEntity;

public interface UserService {
    UserEntity getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDTO profileUpdateRequestDto);

    UserDTO getMyProfile();
}
