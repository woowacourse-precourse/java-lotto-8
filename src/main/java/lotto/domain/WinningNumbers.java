package lotto.domain;

import lotto.util.ErrorMessage;

import java.util.*;

public class WinningNumbers {
    private static final int SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private final List<Integer> main;
    private final int bonus;

    public WinningNumbers(List<Integer> main, int bonus) {
        validateMain(main);
        validateBonus(bonus, main);
        this.main = Collections.unmodifiableList(new ArrayList<>(main));
        this.bonus = bonus;
    }

    // 컨트롤러에서 단계별 루프를 돌리기 위해 공개
    public static void validateMain(List<Integer> main) {
        requireSize(main);
        requireNoDuplicate(main);
        checkRange(main);
    }

    public static void validateBonus(int bonus, List<Integer> main) {
        requireRange(bonus);
        requireNotOverlapWithMain(bonus, main);
    }

    private static void requireSize(List<Integer> main) {
        if (main == null || main.size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessage.WIN_SIZE_6.message());
        }
    }

    private static void requireNoDuplicate(List<Integer> main) {
        Set<Integer> set = new HashSet<>(main);
        if (set.size() != SIZE) {
            throw new IllegalArgumentException(ErrorMessage.WIN_DUPLICATE.message());
        }
    }

    private static void checkRange(List<Integer> main) {
        for (int n : main) {
            requireRange(n);
        }
    }

    private static void requireRange(int n) {
        if (n < MIN || n > MAX) {
            throw new IllegalArgumentException(ErrorMessage.NUMBER_OUT_OF_RANGE.message());
        }
    }

    private static void requireNotOverlapWithMain(int bonus, List<Integer> main) {
        if (main.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATE_WITH_WIN.message());
        }
    }

    public List<Integer> main() { return main; }
    public int bonus() { return bonus; }
}
