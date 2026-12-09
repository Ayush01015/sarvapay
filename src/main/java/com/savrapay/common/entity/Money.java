package com.savrapay.common.entity;

import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

@Embeddable
public class Money implements Comparable<Money> {
    private long amountUnits;
    private String currency;

    protected Money() {} // Required for Hibernate

    private Money(long amountUnits, String currency) {
        if (currency == null || currency.trim().length() != 3) {
            throw new IllegalArgumentException("Currency must be a 3-letter ISO 4217 code (e.g., INR, USD)");
        }
        this.amountUnits = amountUnits;
        this.currency = currency.toUpperCase();
    }

    public static Money of(long amountUnits, String currency) {
        return new Money(amountUnits, currency);
    }

    public static Money INR(long amountUnits) {
        return new Money(amountUnits, "INR");
    }

    public static Money fromRupees(double rupees) {
        long paisa = Math.round(rupees * 100);
        return new Money(paisa, "INR");
    }

    public Money add(Money other) {
        requireSameCurrency(other);
        return new Money(this.amountUnits + other.amountUnits, this.currency);
    }

    public Money subtract(Money other) {
        requireSameCurrency(other);
        return new Money(this.amountUnits - other.amountUnits, this.currency);
    }

    // Calculates percentages for gateway fees (e.g., multiplier of 0.02 for a 2% fee)
    public Money multiply(double multiplier) {
        long newAmount = Math.round(this.amountUnits * multiplier);
        return new Money(newAmount, this.currency);
    }

    public boolean isPositive() {
        return this.amountUnits > 0;
    }

    public boolean isZero() {
        return this.amountUnits == 0;
    }

    // --- Comparisons ---
    @Override
    public int compareTo(Money other) {
        requireSameCurrency(other);
        return Long.compare(this.amountUnits, other.amountUnits);
    }

    public boolean isGreaterThan(Money other) {
        return compareTo(other) > 0;
    }

    public boolean isLessThanOrEqual(Money other) {
        return compareTo(other) <= 0;
    }

    public String toDisplayString() {
        BigDecimal decimalValue = BigDecimal.valueOf(this.amountUnits).divide(BigDecimal.valueOf(100));
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        return format.format(decimalValue);
    }

    private void requireSameCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch: " + this.currency + " vs " + other.currency);
        }
    }
}