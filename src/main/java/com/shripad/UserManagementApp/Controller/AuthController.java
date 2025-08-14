package com.shripad.UserManagementApp.Controller;

import com.shripad.UserManagementApp.Entity.User;
import com.shripad.UserManagementApp.Repository.UserRepository;
import com.shripad.UserManagementApp.dto.LoginRequestDTO;
import com.shripad.UserManagementApp.dto.LoginResponseDTO;
import com.shripad.UserManagementApp.dto.RegisterRequestDTO;
import com.shripad.UserManagementApp.dto.UserDTO;
import com.shripad.UserManagementApp.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService  authService;

    @Autowired
    private UserRepository repository;


    @PostMapping("/register")
    public ResponseEntity<UserDTO> registerNormalUser(@RequestBody RegisterRequestDTO registerRequestDTO)
    {

        return ResponseEntity.ok(authService.registerNormalUser(registerRequestDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody LoginRequestDTO loginRequestDTO)
    {
      LoginResponseDTO loginResponseDTO = authService.login(loginRequestDTO);
       ResponseCookie cookie = ResponseCookie.from("JWT",loginResponseDTO.getJwtToken())
               .httpOnly(true)
               .secure(true)
               .path("/")
               .maxAge(1*60*60)
               .sameSite("Strict")
               .build();

       return  ResponseEntity.ok()
               .header(HttpHeaders.SET_COOKIE,cookie.toString())
               .body(loginResponseDTO.getUserDTO());

    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout()
    {
        return authService.logout();
    }

    @GetMapping("/getCurrentUser")
    public ResponseEntity<?> getCurrentUser(Authentication auth)
    {
        if(auth == null)
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not authenticated");
        }

        String userName = auth.getName();

        User user  = repository.findByUsername(userName).orElseThrow(()->new RuntimeException("User not found!"));

        return ResponseEntity.ok(convertToUserDTO(user));
    }

    public UserDTO convertToUserDTO(User user)
    {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUserName(user.getUsername());
        userDTO.setEmail(user.getEmail());
        userDTO.setRoles(user.getRoles());

        return userDTO;
    }

}
