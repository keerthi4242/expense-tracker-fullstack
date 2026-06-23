package com.example.springbootdemo1.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootdemo1.model.User;
import com.example.springbootdemo1.repository.UserRepository;
import com.example.springbootdemo1.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class Usercontroller {
           @Autowired
           private UserService userservice;
           @Autowired
           private UserRepository userRepository;
           
          @GetMapping("/getUser/{id}")
           public User getUserById(@PathVariable Long id) {
        	   return userservice.getUserById(id);
           }
           @PutMapping("/updateUser/{id}")
           public User updateUser(@PathVariable Long id,@RequestBody User updateUser) {
        	   return userservice.updateUser(id,updateUser);
           }
           @GetMapping("/checkmail/{email}")
           public String checkEmail(@PathVariable String email) {
        	   Optional<User> user = userRepository.findByEmail(email);
        	   if(user.isPresent()) {
        		   return "Email Found";
        	   }
        	   return "Email not Found";
           }
           @GetMapping("/test-email")
           public String testEmail() {
               return userservice.sendTestEmail();
           }
           @PostMapping("/forgot-password")
           public String forgotPassword(
                   @RequestParam String email) {

               return userservice.sendOtp(email);
           }
           @PostMapping("/reset-password")
           public String resetPassword(
                   @RequestParam String email,
                   @RequestParam String otp,
                   @RequestParam String newPassword) {

               return userservice.resetPassword(
                       email,
                       otp,
                       newPassword
               );
           }
         
}
