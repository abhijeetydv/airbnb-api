package com.Airbnb.AirBnb.Dto;

import com.Airbnb.AirBnb.Entities.UserEntity;
import com.Airbnb.AirBnb.Enums.Gender;
import lombok.Data;

@Data
public class GuestDTO {
    private Long id;
    private String name;
    private Gender gender;
    private Integer age;
}
