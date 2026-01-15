package com.pareeksha.controller;

import com.pareeksha.helper.UserFoundException;
import com.pareeksha.model.Role;
import com.pareeksha.model.User;
import com.pareeksha.model.UserRole;
import com.pareeksha.repo.UserRepository;
import com.pareeksha.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @GetMapping("test")
    public String test(){
        return "Welcome to backend api of Pareekshaportal";
    }

    //creating user
    @PostMapping("/")
    public User createUser(@RequestBody User user) throws Exception {

        user.setProfile("default.png");
        //going to encode the password with bcryptpasswordencoder
        user.setPassword(this.bCryptPasswordEncoder.encode(user.getPassword()));

        Set<UserRole> roles = new HashSet<>();

        Role role = new Role();
        role.setRoleId(45L);
        role.setRoleName("NORMAL");

        UserRole userRole = new UserRole();
        userRole.setUser(user);
        userRole.setRole(role);

        roles.add(userRole);

        return this.userService.createUser(user, roles);
    }

    //get user details by username
    @GetMapping("/{username}")
    public User getUser(@PathVariable("username") String username){
        return this.userService.getUser(username);
    }

    // get employee by id rest api
//    @GetMapping("/{id}")
//    public ResponseEntity<User> getEmployeeById(@PathVariable Long id) {
//        User user = userRepository.findById(id)
//                .orElseThrow();
//        return ResponseEntity.ok(user);
//    }

    //delete the user by userId
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable("userId") Long userId){
        this.userService.deleteUser(userId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User currentUser = userRepository.findById(id).orElse(null);
        if (currentUser == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        currentUser.setUsername(updatedUser.getUsername());
        currentUser.setEmail(updatedUser.getEmail());
        currentUser.setFirstName(updatedUser.getFirstName());
        currentUser.setLastName(updatedUser.getLastName());
        currentUser.setPhone(updatedUser.getPhone());
        currentUser.setProfile("default.png");
        userRepository.save(currentUser);
        return new ResponseEntity<>(currentUser, HttpStatus.OK);
    }




//    @PutMapping("/")
//    public User updateUser(@RequestBody User user) {
//        user.setProfile("default.png");
//
//        user.setPassword(this.bCryptPasswordEncoder.encode(user.getPassword()));
////        Set<UserRole> roles = new HashSet<>();
////        Role role = new Role();
////        role.setRoleId(45L);
////        role.setRoleName("NORMAL");
//
////        UserRole userRole = new UserRole();
////        userRole.setUser(user);
////        userRole.setRole(role);
//
////        roles.add(userRole);
//        return this.userService.updateUser(user);
//    }

    @ExceptionHandler(UserFoundException.class)
    public ResponseEntity<?> exceptionHandler(UserFoundException ex){
        return ResponseEntity.ok(ex.getMessage());
    }




}
