package com.savrapay.merchant.dto.Request;

import com.savrapay.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}
