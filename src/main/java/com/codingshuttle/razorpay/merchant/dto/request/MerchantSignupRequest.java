package com.codingshuttle.razorpay.merchant.dto.request;

import com.codingshuttle.razorpay.common.enums.BusinessType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record MerchantSignupRequest (

        @NotNull(message = "Name is required")
        @Size(max = 50 , message = "Name should not be more than 50 characters long")
        String name,

        @Email
        @NotNull(message = "Email is required")
        String email,

        @NotNull(message = "Password is required")
        @Size(message = "Password should be at least 8 character long")
        String password,

        @Size( min = 8, max = 50, message = "Business name should not to be more than 50 characters")
        String businessName,

        BusinessType businessType
)
{
}
