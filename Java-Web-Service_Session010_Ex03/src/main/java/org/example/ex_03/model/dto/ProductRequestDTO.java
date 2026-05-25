package org.example.ex_03.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequestDTO {

    @NotBlank
    private String name;

    @NotNull
    private Long quantity;

    @NotBlank
    private String sku;
}
