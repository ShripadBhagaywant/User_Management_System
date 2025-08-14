package com.shripad.UserManagementApp.service;

import com.shripad.UserManagementApp.Entity.User;
import com.shripad.UserManagementApp.Repository.UserRepository;
import com.shripad.UserManagementApp.dto.ChangePasswordDTO;
import com.shripad.UserManagementApp.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserDTO getUserById(Long id)
    {
        User user  = userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found!"));

        return  convertToUserDTO(user);
    }



    public UserDTO getUserByUserName(String name)
    {
        User user = userRepository.findByUsername(name).orElseThrow(()->new RuntimeException("User not found!"));
        return  convertToUserDTO(user);
    }

    public List<UserDTO> getAllUsers()
    {
        List<User> listOfUsers = userRepository.findAll();

        return listOfUsers.stream()
                .map(this::convertToUserDTO)
                .collect(Collectors.toList());
    }


    public UserDTO changePassword(Long id, ChangePasswordDTO changePasswordDTO)
    {
        User user  = userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found!"));

        if(!passwordEncoder.matches(changePasswordDTO.getCurrentPassword(),user.getPassword()))
        {
            throw  new RuntimeException("Current password is incorrect");
        }

        if(!changePasswordDTO.getNewPassword().equals(changePasswordDTO.getConfirmPassword()))
        {
            throw  new RuntimeException("Password does not match and it is incorrect");
        }

        user.setPassword(passwordEncoder.encode(changePasswordDTO.getNewPassword()));
        User saveUser = userRepository.save(user);

        return  convertToUserDTO(saveUser);
    }

    public UserDTO updateUser(Long id, UserDTO userDTO) {

        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found!"));

        user.setEmail(userDTO.getEmail());
        user.setUsername(userDTO.getUsername());

        User saveUser = userRepository.save(user);
        return convertToUserDTO(saveUser);

    }


    public void deleteUser(Long id)
    {
        userRepository.deleteById(id);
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
