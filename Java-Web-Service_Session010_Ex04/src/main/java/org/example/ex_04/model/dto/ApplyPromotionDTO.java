package org.example.ex_04.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ApplyPromotionDTO {

    @NotNull
    private Long orderId;

    @NotBlank
    private String promoCode;
}