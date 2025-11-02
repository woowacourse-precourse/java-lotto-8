package lotto.util;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    public static List<Integer> parseWinningNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표로 구분된 숫자 형식이어야 합니다.");
        }
    }
}
