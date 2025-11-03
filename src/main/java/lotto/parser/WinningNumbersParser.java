package lotto.parser;

import java.util.ArrayList;
import java.util.List;
import lotto.util.InputValidator;

public class WinningNumbersParser {
    public static List<Integer> parse(String raw) {
        String trimmed = InputValidator.checkBlank(raw, "당첨 번호를 입력해 주세요.");
        List<String> tokens = splitByComma(trimmed);

        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int number = InputValidator.parseToInt(token, "당첨 번호는 정수만 입력 가능합니다.");
            InputValidator.validateRange(number, "당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
            numbers.add(number);
        }

        InputValidator.validateCount(numbers, "당첨 번호는 6개의 숫자여야 합니다.");
        InputValidator.validateDuplicate(numbers, "당첨 번호에 중복된 숫자가 있습니다.");

        return numbers;
    }

    private static List<String> splitByComma(String input) {
        String[] parts = input.split(",");
        List<String> tokens = new ArrayList<>();
        for (String part : parts) {
            tokens.add(part.trim());
        }
        return tokens;
    }
}