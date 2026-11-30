package com.uet.banking;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Task 2: an immutable record. Its fields cannot change after construction,
 * and the compact constructor refuses to build an invalid object (fail-fast).
 */
public record BankTransfer(String fromAccount, String toAccount, BigDecimal amount) {

    public BankTransfer {
        Objects.requireNonNull(fromAccount, "fromAccount must not be null");
        Objects.requireNonNull(toAccount, "toAccount must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be strictly positive but was " + amount);
        }
    }
}
