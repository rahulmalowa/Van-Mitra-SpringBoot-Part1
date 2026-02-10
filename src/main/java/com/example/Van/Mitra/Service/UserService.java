package com.example.Van.Mitra.Service;

//import com.example.Van.Mitra.dto.UserDTO;
//import com.example.Van.Mitra.Repository.UserRepository;
import com.example.Van.Mitra.Controller.UserController;
import com.example.Van.Mitra.Repository.UserRepository;
import com.example.Van.Mitra.entity.User;
//import com.example.Van.Mitra.mapper.UserMapper;
import com.sun.net.httpserver.HttpsServer;
import com.twilio.http.Response;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
//
//@Service
//@RequiredArgsConstructor
//public class UserService {
//
//    private final UserRepository userRepository;
//
//    @Value("${app.admin.email}")
//    private String adminEmail;
//
//    public User saveUser(@Valid UserDTO dto) {
//
//        User user = UserMapper.toEntity(dto);
//        // 🔐 ROLE DECISION (BACKEND ONLY)
//        if (dto.getEmailId().equalsIgnoreCase(adminEmail)) {
//            user.setRole("ADMIN");
//            user.setApproved(true);
//        } else {
//            user.setRole("USER");
//            user.setApproved(false);
//        }
//        User savedUser = userRepository.save(user);
//
//        return userRepository.save(savedUser);
//    }
//
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//
//    // Get User By Id
//    public User getUserById(Long id) {
//        return userRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
//    // Approve User
//    public User approveUser(Long id) {
//        User user = getUserById(id);
//        user.setApproved(true);
//        return userRepository.save(user);
//    }
//
//    // Delete the Existing User
//    public void deleteUser(Long id) {
//        userRepository.deleteById(id);
//    }
//
//    public String requestOfficer(Long id) {
//        User user = getUserById(id);
//        user.setRole("OFFICER");
//        user.setApproved(false);
//        userRepository.save(user);
//        return "Request sent to admin";
//    }
//
//    //Pending Officers List
//    public List<User> pendingOfficers() {
//        return userRepository.findByRoleAndApproved("OFFICER", false);
//    }
//
//
//    // Approve Officer Role Request
//    public String approveOfficer(Long id) {
//        User user = getUserById(id);
//        user.setApproved(true);
//        userRepository.save(user);
//        return "Officer approved";
//    }
//}
//

@Service
public class UserService{
    @Autowired
    UserRepository userRepository;
    // new User Create
    public User saveNewUser(User user){
        return userRepository.save(user);
    }

    // All users get
    public List<User> findAllUser(){
        return userRepository.findAll();
    }

    // get userBy id
    public User getUserById(long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );
    }
    //delete User by id
    public ResponseEntity<?> deleteUserById(long id){
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent())return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    //Update User
    public User updateUser (long id, User user){
        User existingUser = userRepository.findById(id).
                orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));

        // update allowed fields
        if (user.getName() != null) {
            existingUser.setName(user.getName());
        }

        if (user.getEmailId() != null) {
            existingUser.setEmailId(user.getEmailId());
        }

        if (user.getPhone() != null) {
            existingUser.setPhone(user.getPhone());
        }


        return userRepository.save(existingUser);
    }

}
///*
//* Injects value from:
//app.admin.email=admin@gmail.com
//Used to identify the admin user
//✅ Keeps sensitive/config data outs
//* */
