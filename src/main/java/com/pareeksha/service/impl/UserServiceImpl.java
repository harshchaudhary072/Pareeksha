package com.pareeksha.service.impl;

import com.pareeksha.helper.UserFoundException;
import com.pareeksha.model.User;
import com.pareeksha.model.UserRole;
import com.pareeksha.repo.RoleRepository;
import com.pareeksha.repo.UserRepository;
import com.pareeksha.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    //creating user
    @Override
    public User createUser(User user, Set<UserRole> userRoles) throws Exception {
        User local = this.userRepository.findByUsername(user.getUsername());
        if(local != null){
            System.out.println("User is already there !!");
            throw new UserFoundException();
        }
        else{
            //user create
            for (UserRole ur:userRoles)
            {
                roleRepository.save(ur.getRole());
            }

            user.getUserRoles().addAll(userRoles);
            local = this.userRepository.save(user);
        }
        return local;
    }

    //getting user by username
    @Override
    public User getUser(String username) {
        return this.userRepository.findByUsername(username);
    }

    @Override
    public void deleteUser(Long userId) {
        this.userRepository.deleteById(userId);
    }

    @Override
    public User updateUser(User user) {
//        for (UserRole ur:userRoles)
//        {
//            roleRepository.save(ur.getRole());
//        }
//        user.setProfile("default.png");
        //user.getUserRoles().addAll(userRoles);
        return this.userRepository.save(user);
    }




//    @Override
//    public void updateUser(User user) {
//        // code to update user goes here
//        Optional<User> optionalUser = userRepository.findById(user.getId());
//        if (optionalUser.isPresent()) {
//            User userToUpdate = optionalUser.get();
//            // Update the user's fields
//            userToUpdate.setUsername(user.getUsername());
//            userToUpdate.setEmail(user.getEmail());
//            userToUpdate.setFirstName(user.getFirstName());
//            userToUpdate.setLastName(user.getLastName());
//            // Save the updated user to the database
//            userRepository.save(userToUpdate);
//
//        }
//    }
}
