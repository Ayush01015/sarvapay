package com.savrapay.merchant.entity;


import com.savrapay.common.enums.BusinessType;
import com.savrapay.common.enums.MerchantStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "merchants")
public class Merchant {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false, length = 15)
    private String contactNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BusinessType businessType;

    @Column(nullable = false, length = 200)
    private String businessName;

    @Column(nullable = false)
    private String websiteURL;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MerchantStatus merchantStatus;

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
