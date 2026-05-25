package org.example.ex_03.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InventoryRequestDTO {

    @NotBlank
    private String sku;

    @NotNull
    private Long quantity;

    @NotNull
    private Long keeperId;
}
