package com.infotike.rh_backend.Controller;

import com.infotike.rh_backend.Config.JwtService;
import com.infotike.rh_backend.Config.AuthRequest;
import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Service.UserInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserInfoService userInfoService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserInfo userInfo) {
        return ResponseEntity.ok(userInfoService.addUser(userInfo));
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest authRequest) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getEmail(),
                        authRequest.getPassword()
                )
        );

        if (auth.isAuthenticated()) {
            String token = jwtService.generateToken(authRequest.getEmail());
            return ResponseEntity.ok(token);
        } else {
            throw new UsernameNotFoundException("Invalid user request");
        }
    }

    // ✅ GET ALL USERS (ADMIN ONLY)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public List<UserInfo> getAllUsers() {
        return userInfoService.getAllUsers();
    }

    // ✅ GET USER BY ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users/{id}")
    public UserInfo getUser(@PathVariable Long id) {
        return userInfoService.getUser(id);
    }

    // ✅ UPDATE PARTIEL
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/users/{id}")
    public ResponseEntity<UserInfo> updateUser(
            @PathVariable Long id,
            @RequestBody UserInfo updatedUser
    ) {
        return ResponseEntity.ok(userInfoService.updateUser(id, updatedUser));
    }

    // ✅ DELETE USER
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userInfoService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}
