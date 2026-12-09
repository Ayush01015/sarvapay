package com.savrapay.merchant.controller;
import com.savrapay.merchant.dto.Request.MerchantSignupRequest;
import com.savrapay.merchant.dto.Response.MerchantResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    @PostMapping
    public ResponseEntity<MerchantResponse> signUp(@RequestBody MerchantSignupRequest request) {

    }
}
