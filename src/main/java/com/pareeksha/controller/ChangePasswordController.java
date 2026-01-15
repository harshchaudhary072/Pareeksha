package com.pareeksha.controller;

import com.pareeksha.model.User;
import com.pareeksha.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChangePasswordController {

    @Autowired
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private final UserRepository userRepository;

    public ChangePasswordController(BCryptPasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @PostMapping("/change-password/{userId}")
    public ResponseEntity<Object> changePassword(@PathVariable Long userId, @RequestBody Map<String, String> request) {
        String oldPassword = request.get("oldPassword");
        String newPassword = request.get("newPassword");

        //Find the user by userId
        User user = userRepository.findById(userId).orElseThrow();

        //Validate if the old password matches
        if(passwordEncoder.matches(oldPassword, user.getPassword())) {
            //Update the user with new password
            user.setPassword(passwordEncoder.encode(newPassword));
            //Save the user to the database
            userRepository.save(user);
            //return success message
            return new ResponseEntity<>("Password updated successfully", HttpStatus.OK);
        }else {
            //return error message
            return new ResponseEntity<>("Incorrect old password", HttpStatus.BAD_REQUEST);
        }
    }
}
