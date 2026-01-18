package com.nocap.infra;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AmazonUrlParser {

    private static final Pattern ASIN_PATTERN =
            Pattern.compile("/dp/([A-Z0-9]{10})");

    public static String extractAsin(String url) {
        Matcher matcher = ASIN_PATTERN.matcher(url);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid Amazon URL");
        }
        return matcher.group(1);
    }

    public static String canonicalUrl(String asin) {
        return "https://www.amazon.in/dp/" + asin;
    }
}
