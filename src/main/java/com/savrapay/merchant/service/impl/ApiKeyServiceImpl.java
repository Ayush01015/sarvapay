package com.savrapay.merchant.service.impl;

import com.savrapay.common.exceptions.ResourceNotFoundException;
import com.savrapay.common.util.RandomizerUtil;
import com.savrapay.merchant.Repository.ApiKeyRepository;
import com.savrapay.merchant.Repository.MerchantRepository;
import com.savrapay.merchant.dto.Request.CreateApiKeyRequest;
import com.savrapay.merchant.dto.Response.ApiKeyCreateResponse;
import com.savrapay.merchant.entity.ApiKey;
import com.savrapay.merchant.entity.Merchant;
import com.savrapay.merchant.service.ApikeyService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApiKeyServiceImpl implements ApikeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;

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
}
