package lotto.domain;

import lotto.Lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {
    private static final String ERROR_PREFIX = "[ERROR]";

    private final Set<Integer> main;

    public WinningNumbers(List<Integer> main) {
        validateMain(main);
        this.main = new HashSet<>(main);
    }

    private void validateMain(List<Integer> numbers) {
        if (numbers == null || numbers.size() != Lotto.LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 당첨 번호는 6개여야 합니다.");
        }
        // Lotto를 통해 범위(1~45)/중복 검증을 재사용
        new Lotto(numbers);
    }

    public boolean contains(int number) {
        return main.contains(number);
    }

    public Set<Integer> numbers() {
        return Set.copyOf(main);
    }
}
