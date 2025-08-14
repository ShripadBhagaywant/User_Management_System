package com.shripad.UserManagementApp.Controller;

import com.shripad.UserManagementApp.dto.RegisterRequestDTO;
import com.shripad.UserManagementApp.dto.UserDTO;
import com.shripad.UserManagementApp.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private AuthService authService;
    @PostMapping("/registerAdmin")
    public ResponseEntity<UserDTO> registerAdminUser(@RequestBody RegisterRequestDTO registerRequestDTO)
    {

        return ResponseEntity.ok(authService.registerAdminUser(registerRequestDTO));
    }

}
