package com.example.Spring_sec_demo.Service;


import com.example.Spring_sec_demo.Repo.Repo;
import com.example.Spring_sec_demo.model.User;
import com.example.Spring_sec_demo.model.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class MyUserDetailsServices implements UserDetailsService {

    @Autowired
    private Repo repo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = repo.findByUsername(username);
        if(user == null){
            throw new UsernameNotFoundException("user not found");
        }
        return new UserPrinciple(user);
    }
}
