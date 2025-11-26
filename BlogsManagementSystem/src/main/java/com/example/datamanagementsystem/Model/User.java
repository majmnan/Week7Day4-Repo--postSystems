package com.example.datamanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Username must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9 ]+$", message = "Username can only contain letters, numbers, and spaces")
    @Column(columnDefinition = "varchar(20) not null unique")
    private String username;

    @NotNull(message = "Password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,20}$", message = "Password must be 8-20 chars, include uppercase, lowercase, digit, and special character")
    @Column(columnDefinition = "varchar(60) not null") // changed to 60 for hashed passwords
    private String password;

    @NotNull(message = "Email is required")
    @Email(message = "Email must be valid")
    @Column(columnDefinition = "varchar(30) not null unique")
    private String email;


    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date")
    private LocalDate registrationDate;




}
