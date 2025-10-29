package lotto.common.utils;

import static lotto.common.exception.ErrorMessage.INVALID_NUMBER;

import java.util.List;
import java.util.stream.Stream;
import lotto.common.exception.LottoException;

public class SplitterUtils {

    private static final String COMMA_DELIMITER = ",";

    private SplitterUtils() {
    }

    public static List<Integer> splitByComma(final String input) {
        try {
            return Stream.of(input.split(COMMA_DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (final NumberFormatException e) {
            throw new LottoException(INVALID_NUMBER);
        }
    }
}
