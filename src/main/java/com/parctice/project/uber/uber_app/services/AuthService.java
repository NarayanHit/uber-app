package com.parctice.project.uber.uber_app.services;

import com.parctice.project.uber.uber_app.dto.DriverDto;
import com.parctice.project.uber.uber_app.dto.SignupDto;
import com.parctice.project.uber.uber_app.dto.UserDto;

public interface AuthService {

    String login(String email, String password);

    UserDto signUp(SignupDto signupDto);

    DriverDto onboardDriver(Long userId);



}
