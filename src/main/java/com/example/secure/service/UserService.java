package com.example.secure.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.secure.model.Users;
import com.example.secure.repository.UserRepo;
@Service
public class UserService{
   @Autowired
   private UserRepo repo;

   private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
   public Users register(Users user)
   {
    user.setPassword(encoder.encode(user.getPassword()));
    repo.save(user);
    return user;
   }

}