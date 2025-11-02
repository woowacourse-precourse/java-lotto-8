package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class WinningNumbers {
    private final Lotto winning;
    private final int bonus;

    public WinningNumbers(List<Integer> numbers, int bonus) {
        this.winning = new Lotto(numbers);
        validateBonus(bonus, winning.numbers());
        this.bonus = bonus;
    }

    private void validateBonus(int bonus, List<Integer> winningNumbers) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public int matchCount(Lotto ticket) {
        Set<Integer> winSet = new HashSet<>(winning.numbers());
        int cnt = 0;
        for (int n : ticket.numbers()) if (winSet.contains(n)) cnt++;
        return cnt;
    }

    public boolean isBonusMatched(Lotto ticket) {
        return ticket.numbers().contains(bonus);
    }
}