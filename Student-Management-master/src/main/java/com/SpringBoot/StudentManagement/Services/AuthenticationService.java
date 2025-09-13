package com.SpringBoot.StudentManagement.Services;

import com.SpringBoot.StudentManagement.Model.Enum.Role;
import com.SpringBoot.StudentManagement.Model.Login;
import com.SpringBoot.StudentManagement.Model.User;
import com.SpringBoot.StudentManagement.Repository.UserRepository;
import com.SpringBoot.StudentManagement.Security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthenticationService implements UserDetailsService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;

    public ResponseEntity<String> register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null)
            user.setRole(Role.STUDENT);

        // Check if username, email, or phone already exists
        if (userRepository.existsByUsername(user.getUsername())) {
            return new ResponseEntity<>("Username already exists", HttpStatus.CONFLICT);
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
        }
        if (userRepository.existsByPhoneNumber(user.getPhoneNumber())) {  // ✅ added
            return new ResponseEntity<>("Phone number already exists", HttpStatus.CONFLICT);
        }

        // Save the user
        userRepository.save(user);
        return new ResponseEntity<>("Registered Successfully...", HttpStatus.CREATED);
    }

    public ResponseEntity<?> login(Login login) {
        try {
            Authentication authentication = new UsernamePasswordAuthenticationToken(login.getEmail(), login.getPassword());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }

        Optional<User> userOptional = userRepository.findByEmail(login.getEmail());
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            String token = jwtUtils.generateToken(new HashMap<>(), user);

            // Return JSON containing both token and role
            HashMap<String, String> response = new HashMap<>();
            response.put("token", token);
            response.put("role", user.getRole().name()); // convert enum to string

            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
        }
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(" User Not Found with UserName : " + email));
    }
}
