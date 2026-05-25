package org.example.ex_02.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotNull
    private Long userId;

    @Min(0)
    private Double balance;
}