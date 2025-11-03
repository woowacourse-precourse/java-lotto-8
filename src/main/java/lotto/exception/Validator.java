package lotto.exception;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Validator {
    public static int parsePositiveInt(String value) {
        try {
            int number = Integer.parseInt(value.trim());

            if (number <= 0)
                throw new IllegalArgumentException();

            return number;

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("[ERROR] 양의 정수를 입력해야 합니다.");
        }
    }

    public static void validateAmount(int amount) {
        if (amount % 1000 != 0)
            throw new IllegalArgumentException("[ERROR] 1000원 단위로 입력해야 합니다.");
    }

    public static void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
    }

    public static List<Integer> parseWinNumber(String raw) {
        String[] parts = raw.split(",");
        if (parts.length != 6) {
            throw new IllegalArgumentException("[ERROR] 쉼표로 구분된 6개의 숫자를 입력해야 합니다.");
        }
        return Arrays.stream(parts)
                .map(String::trim)
                .map(Validator::parseInt1to45)
                .toList();
    }

    public static int parseInt1to45(String s) {
        try {
            int n = Integer.parseInt(s);
            validateNumberRange(n);
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
        }
    }

    public static void validateNumberRange(int n) {
        if (n < 1 || n > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public static void validateNumberRange(List<Integer> nums) {
        for (int n : nums) validateNumberRange(n);
    }


    public static void validateNoDuplicates(List<Integer> nums) {
        Set<Integer> set = new HashSet<>(nums);
        if (set.size() != nums.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public static void validateNoDuplicates(List<Integer> nums, int bonus) {
        if (nums.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
