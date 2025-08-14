package com.shripad.UserManagementApp.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {

    @NotBlank
    @Size(min = 3,max = 50)
    private String username;


    @NotBlank
    @Size(max = 70)
    @Email
    private String email;

    @NotBlank
    @Size(min = 4 , max = 15)
    private String password;


    public @NotBlank @Size(min = 3, max = 50) String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank @Size(min = 3, max = 50) String userName) {
        this.username = userName;
    }

    public @NotBlank @Size(max = 70) @Email String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank @Size(max = 70) @Email String email) {
        this.email = email;
    }

    public @NotBlank @Size(min = 4, max = 15) String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank @Size(min = 4, max = 15) String password) {
        this.password = password;
    }
}
