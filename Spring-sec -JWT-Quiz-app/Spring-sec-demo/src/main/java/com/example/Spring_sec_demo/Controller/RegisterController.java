package com.example.Spring_sec_demo.Controller;

import com.example.Spring_sec_demo.Service.JwtService;
import com.example.Spring_sec_demo.Service.RegisterService;
import com.example.Spring_sec_demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.boot.autoconfigure.pulsar.PulsarProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class RegisterController {


     @Autowired
     private RegisterService registerService;

     @Autowired
     private AuthenticationManager authenticationManager;


     @Autowired
     private JwtService  jwtService;
    @PostMapping("/register")
    public User userregister(@RequestBody User user){

       return  registerService.saveUser(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody User user){

        Authentication authentication =  authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

        if(authentication.isAuthenticated()) {
            return jwtService.generatetoken(user.getUsername());
        }else {
            return "login Fail";
        }

    }


    @GetMapping("/validate")
    public String validateToken(@RequestParam String token){

        jwtService.validateToken(token);

        return "Token is valid";
    }
}
