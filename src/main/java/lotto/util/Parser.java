package lotto.util;

import java.util.Arrays;
import java.util.List;

public class Parser {
    public static int parseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(("[ERROR] 정수를 입력해 주세요."));
        }
    }

    public static List<Integer> parseNumbers(String str) {
        try {
            String[] parts = str.split(",");
            return Arrays.stream(parts).map(String::trim).map(Integer::parseInt).toList();
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 쉽표로 구분된 정수 6개를 입력해 주세요");
        }
    }
}
