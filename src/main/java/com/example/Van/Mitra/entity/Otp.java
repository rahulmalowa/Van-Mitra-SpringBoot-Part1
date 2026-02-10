package com.example.Van.Mitra.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Otp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String identifier; // phone/email
    private String otp;

    private LocalDateTime expiryTime;
    private boolean used = false;


    // TEMP signup data
    private String name;
    private String email;
    private String phone;
}
