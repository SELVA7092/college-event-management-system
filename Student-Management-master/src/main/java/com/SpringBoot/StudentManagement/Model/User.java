package com.SpringBoot.StudentManagement.Model;

import com.SpringBoot.StudentManagement.Model.Enum.Department;
import com.SpringBoot.StudentManagement.Model.Enum.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Username is mandatory")
    @Size(min = 2, max = 40, message = "Username must be between 2 & 40 characters")
    @Column(name = "user_name")
    private String username;

    @NotNull(message = "Age is mandatory")
    private int age;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email is invalid")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Password is mandatory")
    @Size(min = 8, message = "Password too weak")
    private String password;

    @NotBlank(message = "Phone number is mandatory")
    @Size(min = 10, max = 10, message = "Phone number must be 10 digits")
    @Column(unique = true)
    private String phoneNumber;

    @NotBlank(message = "Gender is mandatory")
    private String gender;

    // ✅ Use enum instead of String
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Department department;

    @Enumerated(EnumType.STRING)
    private Role role;

    // --- UserDetails overrides ---
    @Override
    public String getUsername() {
        return email; // login using email
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    // Custom getter for phone
    public String getName() {
        return username;
    }

    public @NotBlank(message = "Gender is mandatory") String getGender() {
        return gender;
    }

    public void setGender(@NotBlank(message = "Gender is mandatory") String gender) {
        this.gender = gender;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getPhone() {
        return phoneNumber;
    }

    public void setPhone(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
