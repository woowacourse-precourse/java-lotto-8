package lotto.util;

import java.util.ArrayList;
import java.util.List;

public class Parser {
    private static final String ERROR_PREFIX = "[ERROR]";

    public static int parseInt(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 숫자를 입력해야 합니다.");
        }
        String trimmed = input.trim();
        for (int i = 0; i < trimmed.length(); i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                throw new IllegalArgumentException(ERROR_PREFIX + " 숫자를 입력해야 합니다.");
            }
        }
        return Integer.parseInt(trimmed);
    }

    public static List<Integer> parseNumbersCSV(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 빈 값은 허용되지 않습니다.");
        }
        String[] tokens = input.split(",");
        List<Integer> nums = new ArrayList<>();
        for (String token : tokens) {
            String t = token == null ? "" : token.trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException(ERROR_PREFIX + " 빈 값은 허용되지 않습니다.");
            }
            nums.add(parseInt(t));
        }
        return nums;
    }
}
