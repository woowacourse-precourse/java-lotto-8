package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningNumbers {

    private final Set<Integer> numbers;
    private final int bonus;

    public WinningNumbers(List<Integer> six, int bonus) {
        this.numbers = new HashSet<>(six);
        this.bonus = bonus;
    }

    public Set<Integer> numbers() {
        return numbers;
    }

    public boolean isBonusMatched(List<Integer> ticket) {
        return ticket.contains(bonus);
    }
}
