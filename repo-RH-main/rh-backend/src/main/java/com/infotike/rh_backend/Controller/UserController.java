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
import java.util.Map;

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

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserInfo userInfo) {
        System.out.println("=== REGISTER === " + userInfo.getEmail());
        try {
            String result = userInfoService.addUser(userInfo);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            if (e.getMessage() != null && e.getMessage().contains("Duplicate entry")) {
                return ResponseEntity.badRequest().body("Email déjà utilisé");
            }
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest authRequest) {
        System.out.println("=== LOGIN === " + authRequest.getEmail());
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getEmail(),
                        authRequest.getPassword()
                )
        );
        if (auth.isAuthenticated()) {
            UserInfo user = userInfoService.getByEmail(authRequest.getEmail());
            String token = jwtService.generateToken(user);
            System.out.println("Token généré: " + token.substring(0, 20) + "...");
            return ResponseEntity.ok(token);
        } else {
            throw new UsernameNotFoundException("Invalid user request");
        }
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserInfo> getAllUsers() {
        return userInfoService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserInfo getUser(@PathVariable Long id) {
        return userInfoService.getUser(id);
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserInfo> updateUser(
            @PathVariable Long id,
            @RequestBody UserInfo updatedUser) {
        return ResponseEntity.ok(userInfoService.updateUser(id, updatedUser));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        try {
            userInfoService.deleteUser(id);
            return ResponseEntity.ok("User deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Utilisateur non trouvé: " + id);
        }
    }
    @GetMapping("/{id}/solde")
    public ResponseEntity<?> getSolde(@PathVariable Long id) {
        UserInfo user = userInfoService.getUser(id);
        return ResponseEntity.ok(Map.of(
                "soldeConge",   user.getSoldeConge()   != null ? user.getSoldeConge()   : 30,
                "soldeUtilise", user.getSoldeUtilise() != null ? user.getSoldeUtilise() : 0,
                "soldeRestant", (user.getSoldeConge() != null ? user.getSoldeConge() : 30)
        ));
    }

    @PutMapping("/{id}/solde")
    public ResponseEntity<?> updateSolde(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        UserInfo user = userInfoService.getUser(id);
        user.setSoldeConge(body.get("solde"));
        userInfoService.save(user);
        return ResponseEntity.ok(user);
    }
}