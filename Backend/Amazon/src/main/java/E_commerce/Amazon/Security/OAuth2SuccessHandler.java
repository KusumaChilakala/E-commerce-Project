package E_commerce.Amazon.Security;

import E_commerce.Amazon.Repository.UserRepo;
import E_commerce.Amazon.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final JwtService jwtService;
    private final UserRepo userRepo;

    private final CustomUserDetailsService customUserDetailsService;
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        String email = oAuth2User.getAttribute("email");

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(email);

        String token = jwtService.generateToken(userDetails);

        //String token = jwtService.generateToken(userDetails);

        response.sendRedirect(
                "http://localhost:5173/oauth-success?token=" + token
        );
    }
}