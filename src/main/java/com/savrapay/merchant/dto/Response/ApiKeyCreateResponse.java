package com.savrapay.merchant.dto.Response;

import com.savrapay.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
        UUID id,
        String keyId,
        String secretKey,
        Environment environment
) {
}
