package com.example.springbootdemo1.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.springbootdemo1.model.User;
import com.example.springbootdemo1.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	    private UserRepository userrepository;
	  @Autowired
	  private JavaMailSender mailSender;
	  public User registerUser(User user) {
		   Optional<User> existingUser = userrepository.findByEmail(user.getEmail());

		    if (existingUser.isPresent()) {
		        throw new RuntimeException("Email already exists");
		    }	
		    user.setJoinedDate(LocalDate.now());
	       return userrepository.save(user);
	    }
	  public User loginUser(String email, String password) {

		    Optional<User> user = userrepository.findByEmail(email);

		    if (user.isEmpty()) {
		        throw new RuntimeException("User not found");
		    }

		    if (!user.get().getPassword().equals(password)) {
		        throw new RuntimeException("Invalid password");
		    }

		    return user.get();
		}
	  public User getUserById(Long id) {
   	   return userrepository.findById(id).orElse(null);
      }
	  public User updateUser(Long id,User updateUser) {
		  User user = userrepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
               if(user!=null) {
            	   user.setFullName(updateUser.getFullName());
                   user.setPhoneNumber(updateUser.getPhoneNumber());
                   user.setAddress(updateUser.getAddress());

                   return userrepository.save(user);
               }
               return null;
      }
	  
	  public String sendTestEmail() {
		  SimpleMailMessage message = new SimpleMailMessage();
		  message.setTo("challakeerthi614@gmail.com");

		    message.setSubject("Test Email");

		    message.setText("Spring Boot Email Working Successfully");

		    mailSender.send(message);

		    return "Email Sent Successfully";
		}
	  
	  
	  private Map<String,String> otpStorage=new HashMap<>();
	  public String sendOtp(String email) {
		  
		  Optional<User> user = userrepository.findByEmail(email);

		    if(user.isEmpty()) {
		        return "Email Not Found";
		    }

		    String otp = String.valueOf(
		            (int)(Math.random() * 900000) + 100000
		    );

		    otpStorage.put(email, otp);

		    SimpleMailMessage message = new SimpleMailMessage();

		    message.setTo(email);
		    message.setSubject("Password Reset OTP");
		    message.setText("Your OTP is: " + otp);

		    mailSender.send(message);

		    return "OTP Sent Successfully";
		}
	  public String resetPassword(String email,
              String otp,
              String newPassword) {

           String storedOtp = otpStorage.get(email);

     if(storedOtp == null || !storedOtp.equals(otp)) {
           return "Invalid OTP";
             }

              Optional<User> userOpt =userrepository.findByEmail(email);

           if(userOpt.isEmpty()) {
          return "User Not Found";
                 }

                  User user = userOpt.get();

             user.setPassword(newPassword);

             userrepository.save(user);

                 otpStorage.remove(email);
 
                       return "Password Updated Successfully";
                     }


}
