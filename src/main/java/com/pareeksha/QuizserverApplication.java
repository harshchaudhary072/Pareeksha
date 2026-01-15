package com.pareeksha;

import com.pareeksha.helper.UserFoundException;
import com.pareeksha.model.Role;
import com.pareeksha.model.User;
import com.pareeksha.model.UserRole;
import com.pareeksha.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class QuizserverApplication implements CommandLineRunner {

	@Autowired
	private UserService userService;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	public static void main(String[] args) {

		SpringApplication.run(QuizserverApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

//		try{
//			System.out.println("Starting code");
//
//			User user = new User();
//			user.setFirstName("Harsh");
//			user.setLastName("Chaudhary");
//			user.setUsername("ChaudharyJi");
//			user.setPassword(this.bCryptPasswordEncoder.encode("0000"));
//			user.setEmail("abc@gmail.com");
//
//			user.setProfile("default.png");
//			Role role1 = new Role();
//			role1.setRoleId(44L);
//			role1.setRoleName("ADMIN");
//
//			Set<UserRole> userRoleSet = new HashSet<>();
//
//			UserRole userRole = new UserRole();
//			userRole.setRole(role1);
//			userRole.setUser(user);
//			userRoleSet.add(userRole);
//
//			User user1 = this.userService.createUser(user, userRoleSet);
//			System.out.println(user1.getUsername());
//		}
//		catch (UserFoundException e){
//			e.printStackTrace();
//		}
	}
}
