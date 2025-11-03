package lotto.util;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Parser {

    public static int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 이상의 숫자로 입력해주세요.");
        }
    }

    public static List<Integer> parseNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                         .map(Integer::parseInt)
                         .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 범위의 숫자로 입력해주세요.");
        }
    }

    public static int parseNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 범위의 숫자로 입력해주세요.");
        }
    }

}
