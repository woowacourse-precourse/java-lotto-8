package lotto.util;

import static lotto.exception.LottoErrorMessage.NOT_NUMERIC_VALUE;
import static lotto.util.NumberUtil.isNumerical;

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
                    if (isNumerical(number)) {
                        return Integer.parseInt(number);
                    }
                    throw new IllegalArgumentException(NOT_NUMERIC_VALUE.getMessage());
                }).toList();
    }
}
