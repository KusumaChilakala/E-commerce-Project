package E_commerce.Amazon.Security;

import E_commerce.Amazon.Repository.RoleRepo;
import E_commerce.Amazon.Repository.UserRepo;
import E_commerce.Amazon.entity.AuthProvider;
import E_commerce.Amazon.entity.Role;
import E_commerce.Amazon.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest,OAuth2User>
{
    private final UserRepo userRepo;
    private final DefaultOAuth2UserService delegate = new DefaultOAuth2UserService();
    private final RoleRepo roleRepo;
    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        System.out.println("Inside CustomOAuth2UserService");
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        String firstName = oAuth2User.getAttribute("given_name");
        String lastName = oAuth2User.getAttribute("family_name");

        userRepo.findByEmail(email)
                .orElseGet(() -> {

                    Role role = roleRepo.findByName("USER")
                            .orElseThrow(() ->
                                    new RuntimeException("USER not found"));

                    User newUser = User.builder()
                            .email(email)
                            .firstName(firstName)
                            .lastName(lastName)
                            .authProvider(AuthProvider.GOOGLE)   // or authProvider(...)
                            .role(role)
                            .build();

                    return userRepo.save(newUser);
                });

        return oAuth2User;
    }
}
