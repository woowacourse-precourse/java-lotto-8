package lotto.util;

import lotto.constants.ErrorMessage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class LottoConverter {

    public static final String SEPARATOR = ",";
    public static final String SEPARATOR_WITH_SPACE = ", ";

    public static final int PERCENTAGE = 100;

    private static final String PROFIT_RATE_FORMAT = "#,##0.0";
    private static final String PRIZE_FORMAT = "#,###";

    private LottoConverter() {
    }

    public static int stringToInt(String input) {
        if (input == null) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.INPUT_NOT_NUMERIC);
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.INPUT_NOT_NUMERIC);
        }
    }

    public static String integerListToString(List<Integer> numbers) {
        return numbers.stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(SEPARATOR_WITH_SPACE));
    }

    public static List<Integer> stringToIntegerList(String input) {
        try {
            return Arrays.stream(input.split(SEPARATOR))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.ERROR_PREFIX + ErrorMessage.INPUT_NOT_NUMERIC);
        }
    }

    public static String formatProfitRate(double rate) {
        BigDecimal decimal = BigDecimal.valueOf(rate);
        decimal = decimal.setScale(1, RoundingMode.HALF_UP);

        DecimalFormat df = new DecimalFormat(PROFIT_RATE_FORMAT);
        return df.format(decimal.doubleValue());
    }

    public static String formatPrize(long prize) {
        DecimalFormat df = new DecimalFormat(PRIZE_FORMAT);
        return df.format(prize);
    }

}