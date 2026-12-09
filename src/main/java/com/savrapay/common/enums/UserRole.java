package com.savrapay.common.enums;

public enum UserRole {
    // --- Internal Platform Roles (SarVaPay Employees) ---
    SUPER_ADMIN,    // Top-level system owner with access to everything
    ADMIN,          // Platform administrator for day-to-day operations
    SUPPORT,        // Customer service for handling disputes, manual refunds, and tickets
    FINANCE,        // Internal auditor for viewing settlements, ledgers, and compliance

    // --- External User Roles (Clients of SarVaPay) ---
    MERCHANT,       // The business owner accepting payments (e.g., a store owner)
    MERCHANT_DEV,   // The merchant's developer (restricted to API keys, webhooks, and logs)
    CUSTOMER   ,     // The end-user making the payment (if you allow them to save cards/wallets)
    OWNER
}