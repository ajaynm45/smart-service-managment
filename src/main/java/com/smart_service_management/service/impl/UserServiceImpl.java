package com.smart_service_management.service.impl;

import com.smart_service_management.util.JwtUtil;
import com.smart_service_management.dto.request.LoginRequest;
import com.smart_service_management.dto.request.UserRegisterRequest;
import com.smart_service_management.dto.response.LoginResponse;
import com.smart_service_management.dto.response.UserRegisterResponse;
import com.smart_service_management.entity.Role;
import com.smart_service_management.entity.User;
import com.smart_service_management.exception.EmailAlreadyExistsException;
import com.smart_service_management.repository.UserRepository;
import com.smart_service_management.service.UserService;
import io.swagger.v3.oas.annotations.servers.Server;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtUtil jwtUtil;


    @Override
    public UserRegisterResponse registerUser(UserRegisterRequest registerRequest) {

        if(userRepository.existsByEmail(registerRequest.getEmail())){
            throw new EmailAlreadyExistsException("Email already registered");
        }

        User user = User.builder()
                .fullName(registerRequest.getFullName())
                .email(registerRequest.getEmail())
                .password((bCryptPasswordEncoder.encode(registerRequest.getPassword())))
                .role(Role.ROLE_USER)
                .active(true)
                .build();

        userRepository.save(user);

        return new UserRegisterResponse("User Registered Successfully");
    }


    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!bCryptPasswordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.genrateToken(user.getEmail());

        return new LoginResponse(token);

    }

}
