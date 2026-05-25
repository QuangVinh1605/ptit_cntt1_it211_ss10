package org.example.ex_03.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class KeeperRequestDTO {

    @NotBlank
    private String fullName;

    @NotBlank
    private String staffCode;
}
