package lotto.domain;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        if (numbers.size() != new HashSet<>(numbers).size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되지 않아야 합니다.");
        }
    }

    public Integer calculateRank(WinningLotto winningLotto) {
        return LottoRank.matchRank(getNormalWinningCount(winningLotto), getBonusWinningCount(winningLotto));
    }

    public int calculateReturn(WinningLotto winningLotto) {
        return LottoRank.getWinningMoney(calculateRank(winningLotto));
    }

    private int getNormalWinningCount(WinningLotto winningLotto) {
        int normalWinningCount = 0;

        for (Integer number : numbers) {
            if (winningLotto.getNumbers().contains(number)) {
                normalWinningCount += 1;
            }
        }
        return normalWinningCount;
    }

    private int getBonusWinningCount(WinningLotto winningLotto) {
        int bonusWinningCount = 0;

        for (Integer number : numbers) {
            if (winningLotto.getBonusNumber().equals(number)) {
                bonusWinningCount += 1;
            }
        }
        return bonusWinningCount;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
