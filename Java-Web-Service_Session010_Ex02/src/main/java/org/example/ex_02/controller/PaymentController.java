package org.example.ex_02.controller;

import org.example.ex_02.model.dto.*;
import org.example.ex_02.model.entity.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ex_02.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/accounts")
    public UserAccount createAccount(
            @Valid
            @RequestBody
            AccountRequestDTO request
    ){

        return paymentService
                .createAccount(request);

    }

    @PostMapping("/orders")
    public Order createOrder(
            @Valid
            @RequestBody
            OrderRequestDTO request
    ){

        return paymentService
                .createOrder(request);

    }


    @PostMapping("/payment/pay")
    public String pay(
            @Valid
            @RequestBody
            PaymentRequestDTO request
    ){

        return paymentService
                .pay(request);

    }

}