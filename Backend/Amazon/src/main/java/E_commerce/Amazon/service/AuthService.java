package E_commerce.Amazon.service;

import E_commerce.Amazon.dto.AuthResponse;
import E_commerce.Amazon.dto.LoginRequest;
import E_commerce.Amazon.dto.UserRegistrationRequest;
import org.springframework.stereotype.Service;


public interface AuthService {
    String Register(UserRegistrationRequest request);
    AuthResponse login(LoginRequest request);
}
