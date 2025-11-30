package com.lakshman.banking_application.model;

import java.time.LocalDate;

import jakarta.persistence.*;

import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="customers4")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is mandatory")
    private String email;

    @NotBlank(message = "Password is mandatory")
    private String password;

    private String address;

    @NotBlank(message = "Aadhar number is mandatory")
    @Pattern(regexp = "^[0-9]{12}$", message = "Aadhar must be 12 digits")
    private String aadharNumber;

    @NotNull(message = "Date of birth is mandatory")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender is mandatory")
    private String gender;

    @NotBlank(message = "Marital status is mandatory")
    private String maritalStatus;

    private String fatherName;

    private String occupation;

    private String nationality;

    @NotBlank(message = "Account type is mandatory")
    private String accountType; 
    
    private double  amount;

    @Column(unique = true)
    private String accountNumber;

    private LocalDate createdOn;
    @PrePersist
    protected void onCreate() {
        this.createdOn = LocalDate.now(); 
    }
}