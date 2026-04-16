package com.vcube.sbsecapp1.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.sbsecapp1.dto.AuthResponse;
import com.vcube.sbsecapp1.dto.LoginRequest;
@RestController
public class AuthController {
	
	@Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        
        if (request.getUsername().equalsIgnoreCase("Triveni") && request.getPassword().equalsIgnoreCase("Triveni#123") ) {

            String token = jwtUtil.generateToken(request.getUsername());
            return new AuthResponse(token);
        }

        throw new RuntimeException("Invalid credentials");
    }

}
