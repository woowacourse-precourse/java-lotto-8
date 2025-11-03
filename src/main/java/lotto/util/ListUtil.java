package lotto.util;

import static lotto.exception.LottoErrorMessage.NOT_NUMERIC_VALUE;

import java.util.Arrays;
import java.util.List;

public class ListUtil {

    static public List<String> splitWithDelimiter(String input, String delimiter) {
        return Arrays.stream(input.split(delimiter))
                .filter(split -> !split.isBlank())
                .toList();
    }

    static public List<Integer> parsedNumbers(List<String> list) {
        return list.stream()
                .map(number -> {
                    if (!NumberUtil.isNumerical(number)) {
                        throw new IllegalArgumentException(NOT_NUMERIC_VALUE.getMessage());
                    }
                    return Integer.parseInt(number);
                }).toList();
    }
}
