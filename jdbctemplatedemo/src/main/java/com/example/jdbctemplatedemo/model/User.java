package com.example.jdbctemplatedemo.model;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class User {

    @NotBlank(message="Please enter the fullname")
    private String fullName;
    @NotBlank(message="please enter email address")
    @Email(message = "please enter valid email address")
    private String email;
    private String password;
    private String gender;
    private List<String> hobbies;
    private LocalDate dob;
    private String country;
    @Min(value=10,message = " mobile number must be 10 digit")
    private String phone;


}