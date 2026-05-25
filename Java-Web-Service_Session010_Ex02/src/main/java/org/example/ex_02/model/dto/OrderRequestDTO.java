package org.example.ex_02.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDTO {

    @NotNull
    private Long userId;

    @NotNull
    private Double totalAmount;
}