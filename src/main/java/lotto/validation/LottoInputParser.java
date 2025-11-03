package lotto.validation;

import lotto.error.ErrorMessages;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class LottoInputParser {

    private LottoInputParser() {}

    public static List<Integer> parseNumberList(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::strip)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER_INPUT);
        }
    }

    public static int parseSingleNumber(String input) {
        try {
            return Integer.parseInt(input.strip());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER_INPUT);
        }
    }
}
