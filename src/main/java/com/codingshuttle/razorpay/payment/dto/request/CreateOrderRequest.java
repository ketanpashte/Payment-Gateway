package com.codingshuttle.razorpay.payment.dto.request;

import com.codingshuttle.razorpay.common.entity.Money;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;

public record CreateOrderRequest(

        @NotNull(message = "Amount is required")
        Money amount,

        @Size(max = 100)
        String receipt, // order id (known to merchant)

        Map<String , Object> notes,

        LocalDateTime expiresAt

) {


}
