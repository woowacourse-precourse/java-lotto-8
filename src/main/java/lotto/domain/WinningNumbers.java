package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.util.Validators;

public final class WinningNumbers {
    private final Set<Integer> set;

    public WinningNumbers(List<Integer> numbers) {
        if (numbers == null || numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        set = new HashSet<>(numbers);
        if (set.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
        for (int n : set) {
            Validators.validateNumberRange(n);
        }
    }

    public boolean contains(int n) {
        return set.contains(n);
    }
}
