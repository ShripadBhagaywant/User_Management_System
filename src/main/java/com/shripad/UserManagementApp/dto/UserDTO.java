package com.shripad.UserManagementApp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


import java.util.Set;

public class UserDTO {

    private Long id;

    @NotBlank
    @Size(min=3,max = 50)
    private String username;


    @NotBlank
    @Size(max = 70)
    @Email
    private String email;


    private Set<String> roles;

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank @Size(min = 3, max = 50) String getUsername() {
        return username;
    }

    public void setUserName(@NotBlank @Size(min = 3, max = 50) String username) {
        this.username = username;
    }

    public @NotBlank @Size(max = 70) @Email String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank @Size(max = 70) @Email String email) {
        this.email = email;
    }
}
