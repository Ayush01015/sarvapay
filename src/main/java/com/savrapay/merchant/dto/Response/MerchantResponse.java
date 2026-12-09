package com.savrapay.merchant.dto.Response;

import com.savrapay.common.enums.BusinessType;
import com.savrapay.common.enums.MerchantStatus;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}
