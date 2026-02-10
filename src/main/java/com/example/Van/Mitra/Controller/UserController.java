package com.example.Van.Mitra.Controller;

//import com.example.Van.Mitra.dto.UserDTO;
//import com.example.Van.Mitra.Service.UserService;
import com.example.Van.Mitra.Service.UserService;
import com.example.Van.Mitra.entity.User;
import com.twilio.http.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.http.protocol.HTTP;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
//
//@RestController
//@RequestMapping("/user")
//@RequiredArgsConstructor
//public class UserController {
//
//    private final UserService userService;
//
//      // Create New User
//    @PostMapping
//    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO dto) {
//        try{
//            userService.saveUser(dto);
//            return ResponseEntity.ok("User Created");
//        }
//        catch (Exception e){
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    // Get All Users
//    @GetMapping
//    public List<User> getAllUsers() {
//        return userService.getAllUsers();
//    }
//
//    // Get User By Id
//    @GetMapping("/id/{id}")
//    public User getUserById(@PathVariable Long id) {
//        return userService.getUserById(id);
//    }
//
//    // delete User
//    @DeleteMapping("/id/{id}")
//    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//        userService.deleteUser(id);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }
//
//    // Update User
////    @PutMapping("id/{myId}")
////    public void updateUserById(@RequestBody User newUser, @PathVariable long id){
////        User user =
////    }
//    @PutMapping("/request-officer/{id}")
//    public String requestOfficer(@PathVariable Long id) {
//        return userService.requestOfficer(id);
//    }
//
//    @GetMapping("/pending-officers")
//    public List<User> pendingOfficers() {
//        return userService.pendingOfficers();
//    }
//
//    @PutMapping("/approve-officer/{id}")
//    public String approveOfficer(@PathVariable Long id) {
//        return userService.approveOfficer(id);
//    }
//}


@RestController
@RequestMapping("/user")
 public class UserController{

    @Autowired
    UserService userService;

    //create User
    @PostMapping
    public User createUser(@RequestBody User user){
       return userService.saveNewUser(user);
    }

    //get all user
    @GetMapping("/all-users")
    public List<User> getAllUser(){
        return userService.findAllUser();
    }

    // get User by id
    @GetMapping("id/{id}")
    public User getUserById(@PathVariable long id) {
        return userService.getUserById(id);
    }

    // delete User By id
    @DeleteMapping("id/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable long id){
        return userService.deleteUserById(id);
    }


    // update user by id
    @PatchMapping("id/{id}")
    public User updateUserById(@PathVariable long id, @RequestBody User user){
        return userService.updateUser(id,user);
    }


}