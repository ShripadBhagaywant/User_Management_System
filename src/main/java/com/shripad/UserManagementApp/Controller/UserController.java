package com.shripad.UserManagementApp.Controller;

import com.shripad.UserManagementApp.dto.ChangePasswordDTO;
import com.shripad.UserManagementApp.dto.UserDTO;
import com.shripad.UserManagementApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id)
    {
        return  ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/getUserByUserName/{name}")
    public ResponseEntity<UserDTO> getUserByUserName(@PathVariable String name)
    {
        return  ResponseEntity.ok(userService.getUserByUserName(name));
    }

    @GetMapping("/getAllUsers")
    public ResponseEntity<List<UserDTO>> getAllUsers()
    {
        return ResponseEntity.ok(userService.getAllUsers());
    }


    @PutMapping("/changePassword/{id}")
    public ResponseEntity<UserDTO> changePassword(
            @PathVariable Long id,
            @RequestBody ChangePasswordDTO changePasswordDTO) {
        return ResponseEntity.ok(userService.changePassword(id, changePasswordDTO));
    }

    @PutMapping("/updateUser/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO)
    {
        return ResponseEntity.ok(userService.updateUser(id,userDTO));
    }

    @DeleteMapping("deleteUser/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id)
    {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

}
