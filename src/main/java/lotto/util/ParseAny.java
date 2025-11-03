package lotto.util;

import java.util.Set;
import java.util.TreeSet;

public class ParseAny {
    public static Set<Integer> parseSet(String winningNumbers) {
        if (winningNumbers == null || winningNumbers.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력하세요.");
        }

        Set<Integer> verifiedWinningNumbers = new TreeSet<>();
        for (String winningNumber : winningNumbers.split(",")) {
            verifiedWinningNumbers.add(parseInt(winningNumber.trim()));
        }
        if (verifiedWinningNumbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }

        return verifiedWinningNumbers;
    }

    public static int parseInt(String winningNumbers) {
        try {
            return Integer.parseInt(winningNumbers);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }
}
