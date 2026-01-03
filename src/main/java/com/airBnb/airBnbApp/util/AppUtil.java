package com.airBnb.airBnbApp.util;


import com.airBnb.airBnbApp.entity.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class AppUtil {

    public static User getCurrentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}