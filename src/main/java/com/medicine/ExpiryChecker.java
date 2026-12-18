package com.medicine;

import java.time.LocalDate;

public class ExpiryChecker {

    public static String getExpiryStatus(
            LocalDate expiryDate, LocalDate today) {

        if (expiryDate.isBefore(today)) {
            return "EXPIRED";
        }

        if (!expiryDate.isAfter(today.plusDays(30))) {
            return "EXPIRING SOON";
        }

        return "VALID";
    }
}