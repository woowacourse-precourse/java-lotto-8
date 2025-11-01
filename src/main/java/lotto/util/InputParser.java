package lotto.util;

public class InputParser {
    public static int parseToInt(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }
}
