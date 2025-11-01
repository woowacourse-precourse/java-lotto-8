package lotto.domain;

public class WinningLotto {
    private static final int MIN_BONUS_NUMBER = 1;
    private static final int MAX_BONUS_NUMBER = 45;
    private static final String ERROR_INVALID_BONUS_RANGE = "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.";
    private static final String ERROR_DUPLICATE_BONUS_NUMBER = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    private final Lotto winningLotto;
    private final int bonusNumber;

    public WinningLotto(Lotto winningLotto, int bonusNumber) {
        validate(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validate(Lotto winningLotto, int bonusNumber) {
        validateBonusRange(bonusNumber);
        validateBonusDuplicate(winningLotto, bonusNumber);
    }

    private void validateBonusRange(int bonusNumber) {
        if (bonusNumber < MIN_BONUS_NUMBER || bonusNumber > MAX_BONUS_NUMBER) {
            throw new IllegalArgumentException(ERROR_INVALID_BONUS_RANGE);
        }
    }

    private void validateBonusDuplicate(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_DUPLICATE_BONUS_NUMBER);
        }
    }

    public Rank match(Lotto lotto) {
        int matchCount = lotto.countMatch(winningLotto.getNumbers());
        boolean bonusMatch = lotto.contains(bonusNumber);

        return Rank.valueOf(matchCount, bonusMatch);
    }
}