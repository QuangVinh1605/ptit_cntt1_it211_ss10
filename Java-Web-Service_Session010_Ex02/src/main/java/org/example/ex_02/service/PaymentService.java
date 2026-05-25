package org.example.ex_02.service;

import org.example.ex_02.model.dto.*;
import org.example.ex_02.model.entity.*;
import org.example.ex_02.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;
    private final OrderRepository orderRepository;

    //Tạo account
    public UserAccount createAccount(
            AccountRequestDTO request
    ){

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(
                        ()->new RuntimeException("Không tìm thấy user")
                );

        UserAccount account =
                UserAccount.builder()
                        .user(user)
                        .balance(request.getBalance())
                        .build();

        log.info(
                "Tạo account thành công userId={}",
                user.getId()
        );

        return accountRepository.save(account);

    }

    //Tạo Order
    public Order createOrder(
            OrderRequestDTO request
    ){

        User user=userRepository
                .findById(request.getUserId())
                .orElseThrow(
                        ()->new RuntimeException("Không tìm thấy user")
                );

        Order order=
                Order.builder()
                        .user(user)
                        .totalAmount(
                                request.getTotalAmount()
                        )
                        .status("PENDING")
                        .build();

        log.info(
                "Tạo order thành công userId={}",
                user.getId()
        );

        return orderRepository.save(order);

    }


    @Transactional(
            rollbackFor = Exception.class
    )
    public String pay(
            PaymentRequestDTO request
    ){

        try{

            Order order=
                    orderRepository
                            .findById(
                                    request.getOrderId()
                            )
                            .orElseThrow(
                                    ()->new RuntimeException(
                                            "Không tìm thấy order"
                                    )
                            );

            UserAccount account=
                    accountRepository
                            .findByUserId(
                                    request.getUserId()
                            )
                            .orElseThrow(
                                    ()->new RuntimeException(
                                            "Không tìm thấy tài khoản"
                                    )
                            );

            //check quyền sở hữu

            if(
                    !order.getUser()
                            .getId()
                            .equals(
                                    request.getUserId()
                            )
            ){

                log.warn(
                        "User={} cố thanh toán order không thuộc quyền sở hữu",
                        request.getUserId()
                );

                return "Order không thuộc user";
            }


            //đã thanh toán

            if(
                    order.getStatus()
                            .equals("PAID")
            ){

                log.warn(
                        "Order={} đã thanh toán",
                        order.getId()
                );

                return "Order đã thanh toán";
            }


            //giả lập lỗi DB

            if(
                    request.getAmount()==9999
            ){

                throw new RuntimeException(
                        "Đứt kết nối DB"
                );
            }


            //thiếu tiền

            if(
                    account.getBalance()
                            <request.getAmount()
            ){

                log.warn(
                        "Tài khoản user={} không đủ tiền",
                        request.getUserId()
                );

                return "Không đủ tiền";
            }

            account.setBalance(
                    account.getBalance()
                            -request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công orderId={}, amount={}",
                    order.getId(),
                    request.getAmount()
            );

            return "Thanh toán thành công";

        }
        catch(Exception e){

            log.error(
                    "Lỗi hệ thống khi thanh toán",
                    e
            );

            throw e;
        }

    }

}