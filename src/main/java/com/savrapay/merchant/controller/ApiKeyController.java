package com.savrapay.merchant.controller;

import com.savrapay.merchant.dto.Request.CreateApiKeyRequest;
import com.savrapay.merchant.dto.Response.ApiKeyCreateResponse;
import com.savrapay.merchant.service.ApikeyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/merchants/{merchantId}/api-keys")
@RequiredArgsConstructor
public class ApiKeyController {
    private final ApikeyService apikeyService;

    @PostMapping
    public ResponseEntity<ApiKeyCreateResponse> create(@PathVariable UUID merchantId, @Valid @RequestBody CreateApiKeyRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(apikeyService.create(merchantId, request));
    }
}
