package com.example.smart_harms.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "employees")

public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;
    @Email(message = "sahi email daalo")
    @NotBlank(message = "email khali nahi ho sakta")
    @Column(unique = true)
    private String email;
    @NotBlank(message = "Department khali nahi ho sakta")
    private String department;
    private Double salary;
    private String role="EMPLOYEE";
}
