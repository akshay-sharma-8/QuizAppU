package com.example.Spring_sec_demo.Repo;

import com.example.Spring_sec_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo extends JpaRepository<User,Integer> {

    User findByUsername(String username);
    User save(User user);

}
