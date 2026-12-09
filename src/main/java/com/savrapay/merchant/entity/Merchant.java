package com.savrapay.merchant.entity;


import com.savrapay.common.enums.BusinessType;
import com.savrapay.common.enums.MerchantStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "merchants")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Merchant {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(length = 15)
    private String contactNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BusinessType businessType;

    @Column(nullable = false, length = 200)
    private String businessName;

    @Column(length = 200)
    private String websiteURL;

    @Column(length = 200, nullable = false)
    @Enumerated(EnumType.STRING)
    private MerchantStatus status = MerchantStatus.PENDING_KYC;

    @Column(length = 20)
    private String gstID;

    @Column(length = 20)
    private String panID;

    @Column(length = 20)
    private String settlementBankAccountNumber;

    @Column(length = 11)
    private String settlementIfscCode;

    @Column(length = 100)
    private String settlementAccountHolderName;
}
