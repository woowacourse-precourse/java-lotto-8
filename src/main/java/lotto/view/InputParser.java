package lotto.view;

import java.util.ArrayList;
import java.util.List;

public class InputParser {
    public static int parseMoney(String line) {
        line = line.trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    public static List<Integer> parseNumbersCSV(String line) {
        String[] tokens = line.split(",");
        List<Integer> nums = new ArrayList<>();
        for (String t : tokens) {
            String s = t.trim();
            if (s.isEmpty()) {
                throw new IllegalArgumentException("[ERROR] 빈 값은 허용되지 않습니다.");
            }
            try {
                nums.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 번호는 정수여야 합니다.");
            }
        }
        return nums;
    }

    public static int parseBonus(String line) {
        line = line.trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 정수여야 합니다.");
        }
    }
}
