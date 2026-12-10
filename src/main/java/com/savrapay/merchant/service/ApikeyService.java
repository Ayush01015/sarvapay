package com.savrapay.merchant.service;

import com.savrapay.merchant.dto.Request.CreateApiKeyRequest;
import com.savrapay.merchant.dto.Response.ApiKeyCreateResponse;
import com.savrapay.merchant.dto.Response.ApiKeyResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface ApikeyService {

    ApiKeyCreateResponse create(UUID merchantId, @Valid CreateApiKeyRequest request);

    List<ApiKeyResponse> getAllKeysOf(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
}
