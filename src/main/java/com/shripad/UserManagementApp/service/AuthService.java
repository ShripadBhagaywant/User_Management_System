package com.shripad.UserManagementApp.service;

import com.shripad.UserManagementApp.Entity.User;
import com.shripad.UserManagementApp.Repository.UserRepository;
import com.shripad.UserManagementApp.config.JwtService;
import com.shripad.UserManagementApp.dto.LoginRequestDTO;
import com.shripad.UserManagementApp.dto.LoginResponseDTO;
import com.shripad.UserManagementApp.dto.RegisterRequestDTO;
import com.shripad.UserManagementApp.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager manager;


    @Autowired
    private JwtService jwtService;

    public UserDTO registerNormalUser(RegisterRequestDTO registerRequestDTO)
    {
        if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent())
        {
            throw new RuntimeException("Username is already present");
        }

        Set<String> set = new HashSet<>();
        set.add("ROLE_USER");


        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(set);

        User savedUser = userRepository.save(user);

        return convertToUserDTO(savedUser);
    }


    public UserDTO registerAdminUser(RegisterRequestDTO registerRequestDTO)
    {
        if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent())
        {
            throw new RuntimeException("Username is already present");
        }

        Set<String> set = new HashSet<>();
        set.add("ROLE_ADMIN");
        set.add("ROLE_USER");


        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRoles(set);

        User savedUser = userRepository.save(user);

        return convertToUserDTO(savedUser);
    }

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        User user = userRepository.findByUsername(loginRequestDTO.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        manager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword()));

        String jwtToken = jwtService.generateToken(user);

        return LoginResponseDTO.builder()
                .jwtToken(jwtToken)
                .userDTO(convertToUserDTO(user))
                .build();
    }


    public ResponseEntity<String> logout()
    {
        //Create a
        ResponseCookie cookie = ResponseCookie.from("JWT","")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();


        return  ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE,cookie.toString())
                .body("Logout Success");

    }

    public UserDTO convertToUserDTO(User user)
    {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUserName(user.getUsername());
        userDTO.setEmail(user.getEmail());

        return userDTO;
    }

}


