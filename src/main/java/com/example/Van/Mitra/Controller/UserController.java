package com.example.Van.Mitra.Controller;

import com.example.Van.Mitra.Service.UserService;
import com.example.Van.Mitra.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/id/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @DeleteMapping("/id/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @PutMapping("/request-officer/{id}")
    public String requestOfficer(@PathVariable Long id) {
        return userService.requestOfficer(id);
    }

    @GetMapping("/pending-officers")
    public List<User> pendingOfficers() {
        return userService.pendingOfficers();
    }

    @PutMapping("/approve-officer/{id}")
    public String approveOfficer(@PathVariable Long id) {
        return userService.approveOfficer(id);
    }
}
