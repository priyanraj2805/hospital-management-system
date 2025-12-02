package com.codingshuttle.youtube.hospitalmanagementsystem.controller;

import com.codingshuttle.youtube.hospitalmanagementsystem.dto.LoginRequestDto;
import com.codingshuttle.youtube.hospitalmanagementsystem.dto.LoginResponseDto;
import com.codingshuttle.youtube.hospitalmanagementsystem.dto.SignupResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final com.codingshuttle.youtube.hospitalmanagementsystem.security.AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
     return ResponseEntity.ok(authService.login(loginRequestDto));
    }
    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto signupRequestDto){
        return ResponseEntity.ok(authService.signup(signupRequestDto));
    }
}
