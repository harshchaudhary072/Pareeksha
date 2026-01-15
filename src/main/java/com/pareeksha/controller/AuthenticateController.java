package com.pareeksha.controller;

import com.pareeksha.config.JwtUtil;
import com.pareeksha.model.JwtRequest;
import com.pareeksha.model.JwtResponse;
import com.pareeksha.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@CrossOrigin("*")
public class AuthenticateController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/generate-token")
    public ResponseEntity<?> generateToken(@RequestBody JwtRequest jwtRequest) throws Exception {
        System.out.println(jwtRequest);
        try{
            authenticate(jwtRequest.getUsername(),jwtRequest.getPassword());
        }
        catch (UsernameNotFoundException e){
            e.printStackTrace();
            throw new Exception("User not found ");
        }


        //fine area....
        UserDetails userDetails = this.userDetailsService.loadUserByUsername((jwtRequest.getUsername()));

        String token = this.jwtUtil.generateToken(userDetails);
        System.out.println("JWT "+token);

        //{"token":"value"}

        return ResponseEntity.ok(new JwtResponse(token));
    }

    public void authenticate(String username,String password) throws Exception{
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
        }catch (DisabledException e){
            e.printStackTrace();
            throw new Exception("User Disabled "+ e.getMessage());
        }catch (BadCredentialsException e){
            e.printStackTrace();
            throw new Exception("Invalid Credentials "+e.getMessage());
        }
    }

    //return the details of current user
    @GetMapping("/current-user")
    public User getCurrentUser(Principal principal){
        return ((User) this.userDetailsService.loadUserByUsername(principal.getName()));
    }


}
