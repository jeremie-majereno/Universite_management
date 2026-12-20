package com.university.backend.dto.auth;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterStudentRequest {
    @NotBlank private String name;
    @NotBlank @Email private String email;
    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$",
             message = "Password must contain uppercase, lowercase and a number")
    private String password;
    @NotBlank private String studentNumber;
    @NotBlank private String program;
    @Min(1) @Max(5) private Integer year;
}
