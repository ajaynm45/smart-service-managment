package com.smart_service_management.service;

import com.smart_service_management.dto.request.LoginRequest;
import com.smart_service_management.dto.request.UserRegisterRequest;
import com.smart_service_management.dto.response.LoginResponse;
import com.smart_service_management.dto.response.UserRegisterResponse;

public interface UserService {

    UserRegisterResponse registerUser(UserRegisterRequest registerRequest);

    LoginResponse login(LoginRequest request);
}
