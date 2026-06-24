package com.parctice.project.uber.uber_app.services.impl;

import com.parctice.project.uber.uber_app.dto.DriverDto;
import com.parctice.project.uber.uber_app.dto.SignupDto;
import com.parctice.project.uber.uber_app.dto.UserDto;
import com.parctice.project.uber.uber_app.entities.User;
import com.parctice.project.uber.uber_app.entities.enums.Role;
import com.parctice.project.uber.uber_app.exceptions.RuntimeConflictException;
import com.parctice.project.uber.uber_app.repositories.UserRepository;
import com.parctice.project.uber.uber_app.services.AuthService;
import com.parctice.project.uber.uber_app.services.RiderService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private  final ModelMapper modelMapper;
    private final RiderService riderService;

    @Override
    public String login(String email, String password) {
        return "";
    }

    @Override
    @Transactional
    public UserDto signUp(SignupDto signupDto) {
        // Check if user already exists if so then throw an exception
       User user=  userRepository.findByEmail(signupDto.getEmail())
                 .orElse(null);
       if(user!=null){
              throw new RuntimeConflictException("Cannot singUp, User already exists with email: " + signupDto.getEmail());
       }
        User mappedUser = modelMapper.map(signupDto, User.class);
        mappedUser.setRoles(Set.of(Role.RIDER));
        User savedUser = userRepository.save(mappedUser);

        // Since the user will sign up at that time itself he/she will be a
        // rider so we will create a rider profile for that user and
        // also will create a wallet for that rider
           riderService.createNewRider(savedUser);

           // TODO add wallet Related Service call here

        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public DriverDto onboardDriver(Long userId) {
        return null;
    }
 }
