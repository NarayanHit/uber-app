package com.parctice.project.uber.uber_app.controllers;

import com.parctice.project.uber.uber_app.dto.SignupDto;
import com.parctice.project.uber.uber_app.dto.UserDto;
import com.parctice.project.uber.uber_app.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    UserDto signUp(@RequestBody SignupDto signupDto){
            return authService.signUp(signupDto);
        }
}
