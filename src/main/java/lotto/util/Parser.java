package lotto.util;

import java.util.List;
import lotto.exception.ErrorMessage;

public class Parser {
    public long parseMoney(String rawMoney) {
        try {
            return Long.parseLong(rawMoney);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_INPUT.getErrorMessage());
        }
    }

    public List<Integer> parseNumbers(List<String> rawNumbers) {
        return rawNumbers.stream()
                         .map(this::parseNumber)
                         .toList();
    }

    public int parseNumber(String rawNumber) {
        try {
            return Integer.parseInt(rawNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_INPUT.getErrorMessage());
        }
    }
}
