package lotto.support;

import java.util.HashSet;
import java.util.List;

public final class NumberRules {
    public static final int REQUIRED_SIZE = 6;
    public static final int MIN = 1;
    public static final int MAX = 45;

    private NumberRules() {}

    public static void validateSize(final List<Integer> numbers) {
        if (numbers == null || numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public static void validateRange(final List<Integer> numbers) {
        for (int n : numbers) {
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    public static void validateNoDuplicates(final List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public static void validateBonusNotDuplicated(final int bonus, final List<Integer> winning) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
