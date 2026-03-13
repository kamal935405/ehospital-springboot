package com.EhospitalApp.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AmountToWordsConverter {

    private static final String[] units = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven",
        "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] tens = {
        "",        // 0
        "",        // 1
        "Twenty",  // 2
        "Thirty",  // 3
        "Forty",   // 4
        "Fifty",   // 5
        "Sixty",   // 6
        "Seventy", // 7
        "Eighty",  // 8
        "Ninety"   // 9
    };

    public static String convert(BigDecimal amount) {
        if (amount == null) {
            return "Rupees Zero Only";
        }

        // Handle negative amounts
        boolean isNegative = amount.compareTo(BigDecimal.ZERO) < 0;
        amount = amount.abs();

        long dollars = amount.longValue();
        int cents = amount.remainder(BigDecimal.ONE)
                         .movePointRight(2)
                         .setScale(0, RoundingMode.HALF_UP)
                         .intValue();

        String dollarWords = convertToWords(dollars);
        String centWords = cents > 0 ? " and " + cents + "/100" : "";

        String result = "Rupees " + dollarWords + centWords + " Only";
        return isNegative ? "Minus " + result : result;
    }

    private static String convertToWords(long number) {
        if (number == 0) {
            return "Zero";
        }

        String words = "";

        // Handle crore
        if ((number / 10000000) > 0) {
            words += convertToWords(number / 10000000) + " Crore ";
            number %= 10000000;
        }

        // Handle lakh
        if ((number / 100000) > 0) {
            words += convertToWords(number / 100000) + " Lakh ";
            number %= 100000;
        }

        // Handle thousand
        if ((number / 1000) > 0) {
            words += convertToWords(number / 1000) + " Thousand ";
            number %= 1000;
        }

        // Handle hundred
        if ((number / 100) > 0) {
            words += convertToWords(number / 100) + " Hundred ";
            number %= 100;
        }

        // Handle units and tens
        if (number > 0) {
            if (number < 20) {
                words += units[(int) number];
            } else {
                words += tens[(int) (number / 10)];
                if ((number % 10) > 0) {
                    words += " " + units[(int) (number % 10)];
                }
            }
        }

        return words.trim();
    }
}
