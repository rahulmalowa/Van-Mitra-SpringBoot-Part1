package com.example.Van.Mitra.Repository;

import com.example.Van.Mitra.entity.Otp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, Long> {
    Optional<Otp> findTopByIdentifierAndUsedFalseOrderByExpiryTimeDesc(String identifier);
    Optional<Otp> findByIdentifierAndOtp(String identifier, String otp);
}
