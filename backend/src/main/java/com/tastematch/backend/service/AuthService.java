package com.tastematch.backend.service;

import com.tastematch.backend.dto.RegisterRequest;
import com.tastematch.backend.dto.UserResponse;
import com.tastematch.backend.model.User;
import com.tastematch.backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.tastematch.backend.dto.LoginResponse;
import com.tastematch.backend.dto.LoginRequest;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(RegisterRequest request) {
        String uname = request.username();
        String mail = request.email();
        if(userRepository.existsByUsername(uname) ||  userRepository.existsByEmail(mail)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }
        String hash = passwordEncoder.encode(request.password());

        User saved = userRepository.save(new User(uname, mail,hash));
        return new UserResponse(saved.getId(),uname,mail);
    }

    public LoginResponse login(LoginRequest request){
        String uname = request.username();
        String pass = request.password();

        User user = userRepository.findByUsername(uname)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        if (passwordEncoder.matches(pass, user.getPasswordHash())){
            return new LoginResponse("token");
        }else{
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }


    }
}
