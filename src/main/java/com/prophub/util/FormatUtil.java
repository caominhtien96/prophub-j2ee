package com.prophub.util;

import com.prophub.enums.ListingType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

@Component("formatUtil")
public class FormatUtil {

    private static final BigDecimal ONE_BILLION = BigDecimal.valueOf(1_000_000_000L);
    private static final BigDecimal ONE_MILLION = BigDecimal.valueOf(1_000_000L);
    private static final Pattern NON_LATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");

    public String formatPrice(BigDecimal price, ListingType listingType) {
        if (price == null) {
            return "Thỏa thuận";
        }
        String suffix = (listingType == ListingType.RENT) ? "/tháng" : "";
        if (price.compareTo(ONE_BILLION) >= 0) {
            BigDecimal billions = price.divide(ONE_BILLION, 2, RoundingMode.HALF_UP).stripTrailingZeros();
            return billions.toPlainString() + " tỷ" + suffix;
        }
        if (price.compareTo(ONE_MILLION) >= 0) {
            BigDecimal millions = price.divide(ONE_MILLION, 1, RoundingMode.HALF_UP).stripTrailingZeros();
            return millions.toPlainString() + " triệu" + suffix;
        }
        return String.format(Locale.US, "%,.0f đ%s", price.doubleValue(), suffix);
    }

    public String formatPricePerSqm(BigDecimal price, Double area) {
        if (price == null || area == null || area <= 0) {
            return "";
        }
        BigDecimal perSqm = price.divide(BigDecimal.valueOf(area), 0, RoundingMode.HALF_UP);
        if (perSqm.compareTo(ONE_MILLION) >= 0) {
            BigDecimal millions = perSqm.divide(ONE_MILLION, 1, RoundingMode.HALF_UP).stripTrailingZeros();
            return millions.toPlainString() + " triệu/m²";
        }
        return String.format(Locale.US, "%,.0f đ/m²", perSqm.doubleValue());
    }

    public static String toSlug(String input) {
        if (input == null || input.isBlank()) {
            return "item";
        }
        String normalized = input.replace("đ", "d").replace("Đ", "D");
        normalized = Normalizer.normalize(normalized, Normalizer.Form.NFD);
        normalized = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        String noWhitespace = WHITESPACE.matcher(normalized.trim()).replaceAll("-");
        String slug = NON_LATIN.matcher(noWhitespace).replaceAll("");
        slug = slug.replaceAll("-{2,}", "-").replaceAll("^-|-$", "");
        return slug.toLowerCase(Locale.ENGLISH);
    }
}
