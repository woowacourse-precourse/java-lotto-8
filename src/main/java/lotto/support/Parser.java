package lotto.support;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private Parser() {}

    public static int parseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 이상의 정수여야 합니다.");
        }
    }

    public static int parseBoundedInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 번호는 1~45 사이의 정수 하나를 입력해야 합니다.");
        }
    }

    public static List<Integer> parseWinningNums(String s) {
        String[] tokens = s.split(",");

        List<Integer> winningNums = new ArrayList<>();
        for (String t : tokens) {
            winningNums.add(parseBoundedInt(t.trim()));
        }

        return winningNums;
    }
}
