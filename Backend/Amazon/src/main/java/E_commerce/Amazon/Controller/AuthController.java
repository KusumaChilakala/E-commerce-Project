package E_commerce.Amazon.Controller;

import E_commerce.Amazon.dto.AuthResponse;
import E_commerce.Amazon.dto.LoginRequest;
import E_commerce.Amazon.dto.UserRegistrationRequest;
import E_commerce.Amazon.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegistrationRequest request){
        return ResponseEntity.ok(authService.Register(request));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request
    ) {
        System.out.println("Login Controller hit");


        return ResponseEntity.ok(
                authService.login(request)
        );
    }


}
