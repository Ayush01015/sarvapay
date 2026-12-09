package com.savrapay.merchant.service;


import com.savrapay.merchant.dto.Request.MerchantSignupRequest;
import com.savrapay.merchant.dto.Response.MerchantResponse;
import jakarta.validation.Valid;

public interface AuthService {
    MerchantResponse signUp(MerchantSignupRequest request);
}
