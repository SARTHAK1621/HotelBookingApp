package com.airBnb.airBnbApp.dto;

import com.airBnb.airBnbApp.entity.User;
import com.airBnb.airBnbApp.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
}