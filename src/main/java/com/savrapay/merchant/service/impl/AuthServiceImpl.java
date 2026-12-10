package com.savrapay.merchant.service.impl;


import com.savrapay.common.enums.MerchantStatus;
import com.savrapay.common.enums.UserRole;
import com.savrapay.common.exceptions.DuplicateResourceException;
import com.savrapay.merchant.Repository.AppUserRepository;
import com.savrapay.merchant.Repository.MerchantRepository;
import com.savrapay.merchant.dto.Request.MerchantSignupRequest;
import com.savrapay.merchant.dto.Response.MerchantResponse;
import com.savrapay.merchant.entity.AppUser;
import com.savrapay.merchant.entity.Merchant;
import com.savrapay.merchant.service.AuthService;
import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public MerchantResponse signUp(MerchantSignupRequest request){

        if(merchantRepository.existsByEmail(request.email())){
            throw new DuplicateResourceException("DUPLICATE_MERCHANT_EMAIL","Merchant with email Already exist: " + request.email());
        }

        Merchant merchant = Merchant.builder()
                .businessName(request.businessName())
                .businessType((request.businessType()))
                .name(request.name())
                .email(request.email())
                .status(MerchantStatus.PENDING_KYC)
                .build();

        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser.builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(request.password()) // later on we need to encrypt this
                .role(UserRole.OWNER)
                .build();

        appUserRepository.save(appUser);

        return new MerchantResponse(
                merchant.getId(),
                merchant.getName(),
                merchant.getEmail(),
                merchant.getBusinessName(),
                merchant.getBusinessType(),
                merchant.getStatus()
        );
    }
}
