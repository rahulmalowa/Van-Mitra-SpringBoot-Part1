package com.example.Van.Mitra.Controller;

import com.example.Van.Mitra.Service.AuthService;
//import com.example.Van.Mitra.Service.OtpService;
import com.example.Van.Mitra.dto.OtpRequestDTO;
import com.example.Van.Mitra.dto.OtpVerifyDTO;

import com.example.Van.Mitra.dto.UserDTO;
import com.example.Van.Mitra.validation.SignupValidation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private final AuthService authService;

    // SIGNUP → phone + email mandatory
    @PostMapping("/signup")
    public ResponseEntity<?> signup(
            @Validated(SignupValidation.class)
            @RequestBody UserDTO userDTO) {


        authService.signup(userDTO);
        return ResponseEntity.ok("OTP sent successfully");
    }

    // LOGIN → phone OR email
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userDTO) {

        authService.login(userDTO);

        return ResponseEntity.ok("Login successful");
    }


    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpVerifyDTO dto) {
        authService.verifyOtp(dto);
        return ResponseEntity.ok("Signup successful");
    }
}