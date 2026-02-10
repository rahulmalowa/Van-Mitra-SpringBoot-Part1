//package com.example.Van.Mitra.config;
//
//public class SpringSecurity {
//}

/*
           🔐 STEP-BY-STEP: Spring Security (NO JWT)

  ✅ STEP 1: Add Dependency
  ✅ STEP 3: User Entity (Database auth ke liye)
  ✅ STEP 4: In UserRepository add  Optional<User> findByUsername(String username);
  ✅ STEP 5: UserDetailsService (CORE CLASS 🔥) Spring Security yahin se user ko DB se load karta hai.
  ✅ STEP 6: PasswordEncoder (Mandatory) Passwords plain text me nahi rakhte.
  ✅ STEP 7: Security Configuration (MAIN SETUP)

  Login request
   ↓
Spring Security
   ↓
CustomUserDetailsService.loadUserByUsername()
   ↓
UserDetails return
   ↓
Password match
*
* */