package com.railway.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class PNRGenerator {
    private static final Random RAND = new Random();
    public static String generate() {
        String datePart = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyMMdd"));
        int suffix = 1000 + RAND.nextInt(9000);   // 1000-9999
        return datePart + suffix;
    }
    public static String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }
}