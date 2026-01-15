package com.pareeksha.service;

import com.pareeksha.model.User;
import com.pareeksha.model.UserRole;

import java.util.Optional;
import java.util.Set;

public interface UserService {
    //creating user
    public User createUser(User user, Set<UserRole> userRoles) throws Exception;

    //get user by username
    public User getUser(String username);

    //delete user by id
    public void deleteUser(Long userId);

    //updating user
    public User updateUser(User user);

}
