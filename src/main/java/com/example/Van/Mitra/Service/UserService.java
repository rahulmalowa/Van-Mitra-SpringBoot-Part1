package com.example.Van.Mitra.Service;

import com.example.Van.Mitra.Repository.UserRepository;
import com.example.Van.Mitra.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Value("${app.admin.email}")
    private String adminEmail;

    public User saveUser(User user) {

        if (user.getEmailId().equals(adminEmail)) {
            user.setRole("ADMIN");
            user.setApproved(true);
        } else {
            user.setRole("USER");
            user.setApproved(true);
        }

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User approveUser(Long id) {
        User user = getUserById(id);
        user.setApproved(true);
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public String requestOfficer(Long id) {
        User user = getUserById(id);
        user.setRole("OFFICER");
        user.setApproved(false);
        userRepository.save(user);
        return "Request sent to admin";
    }

    public List<User> pendingOfficers() {
        return userRepository.findByRoleAndApproved("OFFICER", false);
    }

    public String approveOfficer(Long id) {
        User user = getUserById(id);
        user.setApproved(true);
        userRepository.save(user);
        return "Officer approved";
    }
}

/*
* Injects value from:
app.admin.email=admin@gmail.com
Used to identify the admin user
✅ Keeps sensitive/config data outs
* */
