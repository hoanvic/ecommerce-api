package com.example.ecommerceapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;

    @Size(min = 4, message = "Username tối thiểu 4 ký tự")
    String username;

    @Size(min = 6, message = "Password tối thiểu 6 ký tự")
    String password;

    String firstName;
    String lastName;
    LocalDate dob;
}
