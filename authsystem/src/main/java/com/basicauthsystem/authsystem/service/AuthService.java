package com.basicauthsystem.authsystem.service;


import com.basicauthsystem.authsystem.dto.LoginRequest;
import com.basicauthsystem.authsystem.dto.SignupRequest;
import com.basicauthsystem.authsystem.entity.Role;
import com.basicauthsystem.authsystem.entity.User;
import com.basicauthsystem.authsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String signup(SignupRequest signupRequest) {

        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setEmail(signupRequest.getEmail());
        user.setRole(Role.USER);

        user.setPassword(
                passwordEncoder.encode(signupRequest.getPassword())
        );
        userRepository.save(user);
        return "user registered successfully";
    }

    public String login(LoginRequest loginRequest) {
        User user = userRepository
                .findByEmail(loginRequest.getEmail())
                .orElseThrow(() ->
                    new RuntimeException("user not found")
                );
        boolean matched =
                passwordEncoder.matches(
                        loginRequest.getPassword(),
                        user.getPassword()
                );
        if(!matched) {
            throw new RuntimeException("invalid password");
        }

        return jwtService.generateToken(user.getEmail() , String.valueOf(user.getRole()));


    }

}
