package com.parctice.project.uber.uber_app.services.impl;

import com.parctice.project.uber.uber_app.dto.DriverDto;
import com.parctice.project.uber.uber_app.dto.SignupDto;
import com.parctice.project.uber.uber_app.dto.UserDto;
import com.parctice.project.uber.uber_app.services.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public String login(String email, String password) {
        return "";
    }

    @Override
    public UserDto signUp(SignupDto signupDto) {
        return null;
    }

    @Override
    public DriverDto onboardDriver(Long userId) {
        return null;
    }
}
