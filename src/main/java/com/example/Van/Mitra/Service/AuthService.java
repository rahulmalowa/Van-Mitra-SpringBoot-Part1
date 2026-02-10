package com.example.Van.Mitra.Service;

import com.example.Van.Mitra.Repository.OtpRepository;
import com.example.Van.Mitra.Repository.UserRepository;
import com.example.Van.Mitra.dto.OtpVerifyDTO;
import com.example.Van.Mitra.dto.UserDTO;
import com.example.Van.Mitra.entity.Otp;
import com.example.Van.Mitra.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final OtpRepository otpRepository;
    @Autowired
    EmailService emailService;

    // SIGNUP LOGIC
    public void signup(UserDTO userDTO) {

        // 1️⃣ Check if already registered
        if (userRepository.existsByEmailId(userDTO.getEmailId())
                || userRepository.existsByPhone(userDTO.getPhone())) {
            throw new RuntimeException("Email or phone already registered");
        }

        // 2️⃣ Generate OTP
        String otpValue = String.valueOf(
                (int) (Math.random() * 900000) + 100000
        );

        // 3️⃣ Save OTP + temp user data
        Otp otp = new Otp();
        otp.setIdentifier(userDTO.getEmailId()); // or phone
        otp.setOtp(otpValue);
        otp.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        otp.setUsed(false);

        otp.setName(userDTO.getName());
        otp.setEmail(userDTO.getEmailId());
        otp.setPhone(userDTO.getPhone());

        otpRepository.save(otp);

        // 4️⃣ Send OTP
        emailService.sendOtp(userDTO.getEmailId(), otpValue);
    }



    // OTP VERIFY LOGIC
    public void verifyOtp(OtpVerifyDTO dto) {

        // 1️⃣ Find OTP
        Otp otp = otpRepository
                .findByIdentifierAndOtp(dto.getIdentifier(), dto.getOtp())
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        // 2️⃣ Check used
        if (otp.isUsed()) {
            throw new RuntimeException("OTP already used");
        }

        // 3️⃣ Check expiry
        if (otp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        // 4️⃣ Create user NOW
        User user = new User();
        user.setName(otp.getName());
        user.setEmailId(otp.getEmail());
        user.setPhone(otp.getPhone());
        user.setEnabled(true);

        userRepository.save(user);

        // 5️⃣ Mark OTP used
        otp.setUsed(true);
        otpRepository.save(otp);
    }


    public void login(UserDTO userDTO) {

        // 1️⃣ Validate input
        if (
                (userDTO.getPhone() == null || userDTO.getPhone().isBlank()) &&
                        (userDTO.getEmailId() == null || userDTO.getEmailId().isBlank())
        ) {
            throw new IllegalArgumentException(
                    "Please enter either phone number or email"
            );
        }

        // 2️⃣ Find user
        User user;

        if (userDTO.getEmailId() != null && !userDTO.getEmailId().isBlank()) {
            user = userRepository.findByEmailId(userDTO.getEmailId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
        } else {
            user = userRepository.findByPhone(userDTO.getPhone())
                    .orElseThrow(() -> new RuntimeException("User not found"));
        }

        // 3️⃣ Check verification
        if (!user.isEnabled()) {
            throw new RuntimeException("User not verified");
        }

        // 4️⃣ Login success (later: JWT/session)
    }
}
