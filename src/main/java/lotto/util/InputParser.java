package lotto.util;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public static int parseToInt(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    public static List<Integer> parseCsvToInts(String raw) {
        String[] tokens = raw.split(",");
        List<Integer> numbers = new ArrayList<>();

        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }
}
