package com.scms.controller;

import com.scms.dto.LoginRequest;
import com.scms.dto.LoginResponse;
import com.scms.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

	@Autowired
 private  AuthService authService;

   AuthController(AuthService authService) {
      this.authService = authService;
   }

 @PostMapping
 public LoginResponse login(@RequestBody LoginRequest request) {
     boolean valid = authService.validateLogin(request.getUsername(), request.getPassword());
     if (valid) {
         return new LoginResponse(true, "Login successful");
     } else {
         return new LoginResponse(false, "Invalid username or password");
     }
 }
}
