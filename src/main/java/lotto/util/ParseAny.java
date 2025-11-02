package lotto.util;

import java.util.Set;
import java.util.TreeSet;

public class ParseAny {
    public static Set<Integer> parseSet(String winningNumbersString) {
        if (winningNumbersString == null || winningNumbersString.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력하세요.");
        }

        Set<Integer> winningNumbers = new TreeSet<>();
        for (String winningNumber : winningNumbersString.split(",")) {
            winningNumbers.add(parseInt(winningNumber.trim()));
        }
        if (winningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }

        return winningNumbers;
    }

    public static int parseInt(String winningNumbersString) {
        try {
            return Integer.parseInt(winningNumbersString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }
}
