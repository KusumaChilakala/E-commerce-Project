package E_commerce.Amazon.service.impl;

import E_commerce.Amazon.Repository.RoleRepo;
import E_commerce.Amazon.Repository.UserRepo;
import E_commerce.Amazon.Security.JwtService;
import E_commerce.Amazon.dto.AuthResponse;
import E_commerce.Amazon.dto.LoginRequest;
import E_commerce.Amazon.dto.UserRegistrationRequest;
import E_commerce.Amazon.entity.Role;
import E_commerce.Amazon.entity.User;
import E_commerce.Amazon.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImple implements AuthService {
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public String Register(UserRegistrationRequest request) {

        if (userRepo.existsByEmail(request.getEmail())){
            throw new RuntimeException("User Email already Exists");
        }

        Role userRole = roleRepo.findByName("USER")
                .orElseThrow(()->new RuntimeException("User role not found"));

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phoneNumber(request.getPhoneNumber())
                .role(userRole)
                .build();

        userRepo.save(user);
        System.out.println("REGISTER HIT");

        return "User registered successfully";
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String jwtToken = jwtService.generateToken(userDetails);

        return new AuthResponse(jwtToken);
    }
}
