package com.example.springSecurity.controller;

import com.example.springSecurity.Service.AuthService;
import com.example.springSecurity.dto.UserRegisterRequestDto;
import com.example.springSecurity.dto.UserRegisterResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private AuthService authService;
    @Autowired
    public UserController(AuthService authService){
        this.authService=authService;
    }

    @GetMapping
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Helloo Users How are you !");
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto registerRequestDto){
        UserRegisterResponseDto userRegisterResponseDto =
                authService.register(registerRequestDto);
        return ResponseEntity.ok(userRegisterResponseDto);
    }
}
