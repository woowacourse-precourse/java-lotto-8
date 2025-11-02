package lotto.domain;

import java.util.List;

public class WinningLotto {
    private static final String BONUS_DUPLICATE_ERROR = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    private static final String RANGE_ERROR = "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
        validateBonusNumber(winningNumbers, bonusNumber);
        this.winningNumbers = new Lotto(winningNumbers); // Lotto의 중복 검증, 범위 검증, 로또 개수 검증
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(List<Integer> numbers, int bonus) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException(RANGE_ERROR);
        }
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(BONUS_DUPLICATE_ERROR);
        }
    }

    public Rank calculateRank(Lotto userLotto) {
        int matchCount = userLotto.countMatch(this.winningNumbers);
        boolean hasBonus = userLotto.contains(this.bonusNumber);

        return Rank.valueOf(matchCount, hasBonus);
    }

}
