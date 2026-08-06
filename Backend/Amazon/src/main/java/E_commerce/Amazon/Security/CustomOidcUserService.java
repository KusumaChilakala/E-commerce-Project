package E_commerce.Amazon.Security;

import E_commerce.Amazon.Repository.RoleRepo;
import E_commerce.Amazon.Repository.UserRepo;
import E_commerce.Amazon.entity.AuthProvider;
import E_commerce.Amazon.entity.Role;
import E_commerce.Amazon.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomOidcUserService extends OidcUserService {

    private final UserRepo userRepo;
    private final RoleRepo roleRepo;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) {

        OidcUser oidcUser = super.loadUser(userRequest);

        String email = oidcUser.getEmail();
        String firstName = oidcUser.getGivenName();
        String lastName = oidcUser.getFamilyName();

        userRepo.findByEmail(email)
                .orElseGet(() -> {

                    Role role = roleRepo.findByName("USER")
                            .orElseThrow(() -> new RuntimeException("USER not found"));

                    User newUser = User.builder()
                            .email(email)
                            .firstName(firstName)
                            .lastName(lastName)
                            .authProvider(AuthProvider.GOOGLE)
                            .role(role)
                            .build();

                    return userRepo.save(newUser);
                });

        return oidcUser;
    }
}