package lotto.controller;

import java.util.Arrays;
import java.util.List;

public class InputParser {


    public int parsePrice(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형태의 입력이 아니거나 너무 큰 범위의 숫자입니다.");
        }
    }

    public List<Integer> parseBasicNumbers(String input) {
        String[] stringNumbers = input.split(",");
        try {
            return Arrays.stream(stringNumbers)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형태의 입력이 아니거나 너무 큰 범위의 숫자입니다.");
        }
    }

    public int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형태의 입력이 아니거나 너무 큰 범위의 숫자입니다.");
        }
    }
}
