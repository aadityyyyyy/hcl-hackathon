package com.hcl.backend.entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String role;   // USER or ADMIN

    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min=6)
    private String password;
    private String phone;

    // Empty constructor (required by JPA)
    public User() {}

    // Constructor
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getPhone() {
    return phone;
}
   public String getRole() {
    return role;
}

public void setRole(String role) {
    this.role = role;
}

    public void setPhone(String phone){
        this.phone = phone;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
