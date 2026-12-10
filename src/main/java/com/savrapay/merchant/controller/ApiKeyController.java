package com.savrapay.merchant.controller;

import com.savrapay.merchant.dto.Request.CreateApiKeyRequest;
import com.savrapay.merchant.dto.Response.ApiKeyCreateResponse;
import com.savrapay.merchant.dto.Response.ApiKeyResponse;
import com.savrapay.merchant.service.ApikeyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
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

    @GetMapping
    public ResponseEntity<List<ApiKeyResponse>> getAllKeys(@PathVariable UUID merchantId){
        return ResponseEntity.status(HttpStatus.OK)
                .body(apikeyService.getAllKeysOf(merchantId));
    }

    @DeleteMapping("/{keyId}")
    public ResponseEntity<Void> revoke(@PathVariable UUID merchantId, @PathVariable UUID keyId){
        apikeyService.revoke(merchantId,keyId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{keyId}/rotate")
    public ResponseEntity<ApiKeyCreateResponse> rotatekey(@PathVariable UUID merchantId, @PathVariable UUID keyId){
        return ResponseEntity.ok(apikeyService.rotate(merchantId,keyId));
    }

}
