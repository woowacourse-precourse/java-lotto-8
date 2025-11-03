package lotto.view.parser;

import lotto.constants.ErrorMessages;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoInputParser {
    private LottoInputParser() {}

    public static List<Integer> parseSixNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(NumberParser::parseInt)
                    .collect(Collectors.toList());
            // 검증은 X, Lotto 생성자에서 수행
            return numbers;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_INPUT_FORMAT);
        }
    }
}
