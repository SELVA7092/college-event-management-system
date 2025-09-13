package com.SpringBoot.StudentManagement.Services;

import com.SpringBoot.StudentManagement.Model.Enum.Department;
import com.SpringBoot.StudentManagement.Model.User;
import com.SpringBoot.StudentManagement.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {


    private final UserRepository userRepository;


    public ResponseEntity<Map<String, Object>> getUserService(String email) {
        User userDetails = userRepository.findByUserDetails(email);
        if (userDetails == null)
            return ResponseEntity.notFound().build();
        log.info(userDetails.getName());
        Map<String, Object> response = Map.of("userName", userDetails.getName(),"age", userDetails.getAge(),"email", userDetails.getEmail(),"phoneNumber", userDetails.getPhoneNumber(),"gender", userDetails.getGender(),"department", userDetails.getDepartment());
        return ResponseEntity.ok(response);
    }


    public Optional<User> getLoggedInUserProfile(String email)
    {
        return(userRepository.findByEmail(email));
    }


    // ---------------- Profile update method ----------------
    @Transactional
    public void updateUserProfile(String email, Map<String, String> payload) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (payload.containsKey("username")) user.setUsername(payload.get("username"));
        if (payload.containsKey("gender")) user.setGender(payload.get("gender"));
        if (payload.containsKey("department"))
            user.setDepartment(Department.valueOf(payload.get("department")));
        if (payload.containsKey("phoneNumber")) user.setPhone(payload.get("phoneNumber"));

        userRepository.save(user);
        log.info("Profile updated for user: {}", email);
    }
}