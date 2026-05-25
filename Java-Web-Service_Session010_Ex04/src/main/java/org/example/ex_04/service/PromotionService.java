package org.example.ex_04.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ex_04.exception.BusinessException;
import org.example.ex_04.model.dto.ApplyPromotionDTO;
import org.example.ex_04.model.dto.PromotionRequestDTO;
import org.example.ex_04.model.entity.Order;
import org.example.ex_04.model.entity.Promotion;
import org.example.ex_04.repository.OrderRepository;
import org.example.ex_04.repository.PromotionRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;

    private final OrderRepository orderRepository;



    public Promotion createPromo(
            PromotionRequestDTO request
    ){

        Promotion promotion=
                Promotion.builder()
                        .code(
                                request.getCode()
                        )
                        .discountPercent(
                                request.getDiscountPercent()
                        )
                        .isActive(
                                request.getIsActive()
                        )
                        .build();

        return promotionRepository
                .save(promotion);

    }



    public Order applyPromotion(
            ApplyPromotionDTO request
    ){

        if(
                request.getPromoCode()
                        .equals("EXPIRED")
        ){

            throw new BusinessException(
                    "Mã giảm giá đã hết hạn"
            );

        }

        if(
                request.getPromoCode()
                        .equals("CRASH")
        ){

            throw new NullPointerException(
                    "Giả lập lỗi"
            );

        }


        Promotion promotion=
                promotionRepository
                        .findByCode(
                                request.getPromoCode()
                        )
                        .orElseThrow(
                                ()->
                                        new BusinessException(
                                                "Không tìm thấy mã"
                                        )
                        );


        if(
                !promotion.getIsActive()
        ){

            throw new BusinessException(
                    "Mã giảm giá không hoạt động"
            );

        }


        Order order=
                orderRepository
                        .findById(
                                request.getOrderId()
                        )
                        .orElseThrow(
                                ()->
                                        new BusinessException(
                                                "Không tìm thấy Order"
                                        )
                        );



        double discount=
                order.getTotalAmount()
                        *
                        promotion.getDiscountPercent()
                        /100.0;

        order.setDiscountAmount(
                discount
        );

        order.setFinalAmount(
                order.getTotalAmount()
                        -discount
        );

        log.info(
                "Áp dụng mã {} thành công",
                promotion.getCode()
        );

        return orderRepository
                .save(order);

    }

}