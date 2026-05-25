package org.example.ex_04.model.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class PromotionRequestDTO {

    @NotBlank
    private String code;

    @Min(value = 1)
    @Max(value = 100)
    private Integer discountPercent;

    private Boolean isActive;
}