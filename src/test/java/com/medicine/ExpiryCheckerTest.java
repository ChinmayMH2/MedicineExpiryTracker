package com.medicine;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;

import org.junit.Test;

public class ExpiryCheckerTest {

    LocalDate today = LocalDate.of(2026, 12, 18);

    @Test
    public void testExpiredMedicine() {
        LocalDate expiry = LocalDate.of(2026, 12, 17);

        assertEquals("EXPIRED",
                ExpiryChecker.getExpiryStatus(expiry, today));
    }

    @Test
    public void testExpiringSoonMedicine() {
        LocalDate expiry = LocalDate.of(2026, 12, 28);

        assertEquals("EXPIRING SOON",
                ExpiryChecker.getExpiryStatus(expiry, today));
    }

    @Test
    public void testValidMedicine() {
        LocalDate expiry = LocalDate.of(2027, 2, 1);

        assertEquals("VALID",
                ExpiryChecker.getExpiryStatus(expiry, today));
    }

    @Test
    public void testExpiryToday() {
        LocalDate expiry = today;

        assertEquals("EXPIRING SOON",
                ExpiryChecker.getExpiryStatus(expiry, today));
    }
}