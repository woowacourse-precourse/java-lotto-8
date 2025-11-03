package lotto.Validate;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class WinningNumbers {
    private WinningNumbers() {}

    public static List<Integer> validate(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 비어있을 수 없습니다.");
        }

        List<Integer> numbers = Arrays.stream(input.split(","))
                .map(token -> {
                    try {
                        return Integer.parseInt(token);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
                    }
                })
                .collect(Collectors.toList());

        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        Set<Integer> unique = numbers.stream().collect(Collectors.toSet());
        if (unique.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복이 있습니다.");
        }

        boolean allInRange = numbers.stream().allMatch(n -> n >= 1 && n <= 45);
        if (!allInRange) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이여야 합니다.");
        }

        return numbers;
    }
}


