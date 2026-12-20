package com.university.backend.dto.grade;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

@Data
public class UpdateGradeRequest {
    @DecimalMin("0") @DecimalMax("20")
    private Double cc;

    @DecimalMin("0") @DecimalMax("20")
    private Double lab;

    @DecimalMin("0") @DecimalMax("20")
    private Double exam;
}
