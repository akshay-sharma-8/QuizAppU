package com.example.Spring_sec_demo.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.xml.crypto.Data;

@Configuration
//@Configuration marks a class that defines Spring beans and application setup.
@EnableWebSecurity
//@EnableWebSecurity enables Spring Security’s web support and activates security filters.
public class SecurityConfig {

      @Autowired
      private UserDetailsService userDetailsService;

      @Autowired
      private JwtFilter jwtFilter;
     @Bean
      public AuthenticationProvider authenticationProvider(){

          DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
          provider.setUserDetailsService(userDetailsService);
//         Tell Spring Security WHERE to find user data
//         provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
//          Tell Spring Security HOW to check the password
         provider.setPasswordEncoder(new BCryptPasswordEncoder(12));


          return provider;

      }
       @Bean
//    @Bean tells Spring to create, store, and use the object returned by the method.
       public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

           
           httpSecurity.csrf(customizer  -> customizer.disable());
           httpSecurity.authorizeHttpRequests(request -> request.requestMatchers("/register",
                   "/login",
                   "/validate").permitAll().anyRequest().authenticated());
           httpSecurity.httpBasic(Customizer.withDefaults());
//           httpSecurity.formLogin(Customizer.withDefaults());
           httpSecurity.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                   .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
           return httpSecurity.build();

       }


       @Bean
     public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception{

         return  authenticationConfiguration.getAuthenticationManager();
     }
}