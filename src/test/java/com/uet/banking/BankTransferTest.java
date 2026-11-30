package com.uet.banking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class BankTransferTest {

    @Test
    void validTransfer_keepsItsValues() {
        BankTransfer t = new BankTransfer("ACC-1", "ACC-2", new BigDecimal("100.00"));
        assertEquals("ACC-1", t.fromAccount());
        assertEquals("ACC-2", t.toAccount());
        assertEquals(new BigDecimal("100.00"), t.amount());
    }

    @Test
    void negativeAmount_isRejectedImmediately() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankTransfer("ACC-1", "ACC-2", new BigDecimal("-1")));
    }

    @Test
    void zeroAmount_isRejected_becauseAmountMustBeStrictlyPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankTransfer("ACC-1", "ACC-2", BigDecimal.ZERO));
    }

    @Test
    void nullFromAccount_isRejected() {
        assertThrows(NullPointerException.class,
                () -> new BankTransfer(null, "ACC-2", BigDecimal.TEN));
    }

    @Test
    void nullToAccount_isRejected() {
        assertThrows(NullPointerException.class,
                () -> new BankTransfer("ACC-1", null, BigDecimal.TEN));
    }

    @Test
    void nullAmount_isRejected() {
        assertThrows(NullPointerException.class,
                () -> new BankTransfer("ACC-1", "ACC-2", null));
    }

    @Test
    void twoTransfersWithSameValues_areEqual_becauseRecordsCompareByValue() {
        BankTransfer a = new BankTransfer("ACC-1", "ACC-2", BigDecimal.TEN);
        BankTransfer b = new BankTransfer("ACC-1", "ACC-2", BigDecimal.TEN);
        assertEquals(a, b);
    }
}
