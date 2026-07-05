package com.codingshuttle.razorpay.merchant.dto.request;

import com.codingshuttle.razorpay.common.enums.Environment;
import jakarta.persistence.Enumerated;

public record CreateApiKeyRequest (

        Environment environment
) {

}

