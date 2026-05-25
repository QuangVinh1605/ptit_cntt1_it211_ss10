package org.example.ex_04.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ex_04.model.dto.ApplyPromotionDTO;
import org.example.ex_04.model.dto.PromotionRequestDTO;
import org.example.ex_04.model.entity.Order;
import org.example.ex_04.model.entity.Promotion;
import org.example.ex_04.service.PromotionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService service;

    @PostMapping
    public Promotion create(
            @Valid
            @RequestBody
            PromotionRequestDTO request
    ){

        return service.createPromo(
                request
        );
    }


    @PostMapping("/apply")
    public Order apply(
            @Valid
            @RequestBody
            ApplyPromotionDTO request
    ){

        return service.applyPromotion(
                request
        );
    }

}
