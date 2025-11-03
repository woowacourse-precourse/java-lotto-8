package lotto.util;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

import java.util.List;

public class Parser {
    public static int parseInt(String stringNumber) {
        try {
            return Integer.parseInt(stringNumber);
        } catch (NumberFormatException e) {
            throw LottoException.from(ExceptionMessage.INTEGER_PARSE_ERROR);
        }
    }

    public static List<Integer> parseIntList(List<String> stringNumbers) {
        return stringNumbers.stream()
                .map(Parser::parseInt)
                .toList();
    }
}
