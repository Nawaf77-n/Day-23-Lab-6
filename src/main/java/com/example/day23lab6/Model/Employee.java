package com.example.day23lab6.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
public class Employee {

    @NotEmpty(message = "id shouldn't be empty")
    @Size(min = 2, message = "Enter more than two digits")
    private String id;
    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, message = "Name should be more than 4 characters")
//    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])")       //(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$")
    private String name;
    @Email
    @NotEmpty(message = "Email cannot be empty")
    private String email;
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must start with 05 and must be 10 digits")
    private String phoneNumber;
    @NotNull
    @Positive
    @Min(26)
    private int age;
    @NotEmpty
    @Pattern(regexp = "^(supervisor|coordinator)", flags = Pattern.Flag.CASE_INSENSITIVE, message = "Position should be between \"supervisor\" or \"coordinator\"")
    private String position;
//    @AssertFalse
    private boolean onLeave = false;
    @NotNull
    @PastOrPresent
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate hireDate;
    @NotNull
    @Positive
    private int annualLeave;
}
