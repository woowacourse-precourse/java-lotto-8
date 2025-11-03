package lotto.util;

import lotto.constants.ErrorMessage;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class LottoConverter {

    public static final String SEPARATOR = ",";
    public static final String SEPARATOR_WITH_SPACE = ", ";

    private LottoConverter() {
    }

    public static int stringToInt(String input) {
        return Integer.parseInt(input);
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

}