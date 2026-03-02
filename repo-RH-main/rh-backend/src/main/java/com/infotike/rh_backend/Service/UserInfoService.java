package com.infotike.rh_backend.Service;

import com.infotike.rh_backend.Entity.UserInfo;
import com.infotike.rh_backend.Repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserInfoService implements UserDetailsService {

    @Autowired
    private UserInfoRepository userInfoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<UserInfo> user = userInfoRepository.findByEmail(email);
        return user.map(UserInfoDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    public String addUser(UserInfo userInfo) {
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        userInfoRepository.save(userInfo);
        return "User added successfully";
    }
    // Méthode pour récupérer par email
    public UserInfo getByEmail(String email) {
        return userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'email : " + email));
    }


    public List<UserInfo> getAllUsers() {
        return userInfoRepository.findAll();
    }

    public UserInfo getUser(Long id) {
        return userInfoRepository.findById(id).orElse(null);
    }
    public UserInfo updateUser(Long id, UserInfo updatedUser) {

        UserInfo existingUser = userInfoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updatedUser.getFirstName() != null)
            existingUser.setFirstName(updatedUser.getFirstName());

        if (updatedUser.getLastName() != null)
            existingUser.setLastName(updatedUser.getLastName());

        if (updatedUser.getEmail() != null)
            existingUser.setEmail(updatedUser.getEmail());

        if (updatedUser.getTelephone() != null)
            existingUser.setTelephone(updatedUser.getTelephone());

        if (updatedUser.getPoste() != null)
            existingUser.setPoste(updatedUser.getPoste());

        if (updatedUser.getDateEmbauche() != null)
            existingUser.setDateEmbauche(updatedUser.getDateEmbauche());

        if (updatedUser.getRole() != null)
            existingUser.setRole(updatedUser.getRole());

        if (updatedUser.getActive() != null)
            existingUser.setActive(updatedUser.getActive());

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty())
            existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));

        return userInfoRepository.save(existingUser);
    }


    // ✅ DELETE
    public void deleteUser(Long id) {
        if (!userInfoRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userInfoRepository.deleteById(id);
    }

    // 🔎 FIND BY EMAIL
    public Optional<UserInfo> findByEmail(String email) {
        return userInfoRepository.findByEmail(email);
    }

    public void save(UserInfo user) {
    }
}
