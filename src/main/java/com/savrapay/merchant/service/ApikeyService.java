package com.savrapay.merchant.service;

import com.savrapay.merchant.dto.Request.CreateApiKeyRequest;
import com.savrapay.merchant.dto.Response.ApiKeyCreateResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface ApikeyService {

    ApiKeyCreateResponse create(UUID merchantId, @Valid CreateApiKeyRequest request);
}
