package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Admin;
import com.example.demo.repository.AdminRepository;

import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    // Admin login endpoint
    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        try {
            Optional<Admin> existing = adminRepository.findByUsernameAndPassword(admin.getUsername(), admin.getPassword());
            if (existing.isPresent()) {
                return "success";
            } else {
                return "invalid";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    // Admin signup endpoint
    @PostMapping("/register")
    public String register(@RequestBody Admin admin) {
        try {
            // Optional: check if username already exists
            Optional<Admin> existing = adminRepository.findByUsernameAndPassword(admin.getUsername(), admin.getPassword());
            if (existing.isPresent()) {
                return "exists"; // admin already exists
            }
            adminRepository.save(admin);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
}
