package com.savrapay.merchant.service.impl;

import com.savrapay.common.enums.Environment;
import com.savrapay.common.exceptions.ResourceNotFoundException;
import com.savrapay.common.util.RandomizerUtil;
import com.savrapay.merchant.Repository.ApiKeyRepository;
import com.savrapay.merchant.Repository.MerchantRepository;
import com.savrapay.merchant.dto.Request.CreateApiKeyRequest;
import com.savrapay.merchant.dto.Response.ApiKeyCreateResponse;
import com.savrapay.merchant.dto.Response.ApiKeyResponse;
import com.savrapay.merchant.entity.ApiKey;
import com.savrapay.merchant.entity.Merchant;
import com.savrapay.merchant.service.ApikeyService;
import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ApiKeyServiceImpl implements ApikeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;

    @Transactional
    public ApiKeyCreateResponse create(UUID merchantId, @Valid CreateApiKeyRequest request){
        Merchant merchant = merchantRepository.findById(merchantId).orElseThrow(()-> new ResourceNotFoundException("Merchant",merchantId));

        String keyId = "svp_" + request.environment().name().toUpperCase() + RandomizerUtil.randomBase64(24);
        String rawSecret = RandomizerUtil.randomBase64(40);

        ApiKey apiKey = ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)
                .environment(request.environment())
                .build();

        apiKey = apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(
                apiKey.getId(),
                keyId,
                rawSecret,
                request.environment()
        );
    }

    public List<ApiKeyResponse> getAllKeysOf(UUID merchantId){
        return apiKeyRepository.findByMerchant_Id(merchantId).stream()
                .map(apiKey -> new ApiKeyResponse(
                        apiKey.getId(),
                        apiKey.getKeyId(),
                        apiKey.getEnvironment(),
                        apiKey.isEnabled(),
                        apiKey.getLastUsedAt(),
                        null
                )).toList();

    }

    @Transactional
    public void revoke(UUID merchantId, UUID keyId){
        //find if key belongs to same merchant or not
        ApiKey key = apiKeyRepository.findById(keyId)
                .filter(k -> k.getMerchant().getId().equals(merchantId))
                .orElseThrow(() -> new ResourceNotFoundException("API_KEY", keyId));

        key.setEnabled(false);
        apiKeyRepository.save(key);
    }

    @Transactional
    public ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId){
        //find if key belongs to same merchant or not
        ApiKey apiKey = apiKeyRepository.findById(keyId)
                .filter(k -> k.getMerchant().getId().equals(merchantId))
                .orElseThrow(() -> new ResourceNotFoundException("API_KEY", keyId));

        //replace old key with newly Generated key and also store old key as previous key
        String newRawSecret = RandomizerUtil.randomBase64(40);
        apiKey.setPreviousKeySecretHash(apiKey.getKeySecretHash());
        apiKey.setKeySecretHash(newRawSecret);
        apiKey.setRotatedAt(LocalDateTime.now());
        apiKey.setGracePeriodExpiresAt(LocalDateTime.now().plusHours(24));
        apiKey = apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(
                apiKey.getId(),
                apiKey.getKeyId(),
                newRawSecret,
                apiKey.getEnvironment()
        );

    }
}
