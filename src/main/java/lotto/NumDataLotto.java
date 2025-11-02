package lotto;

import java.util.List;

public class NumDataLotto {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final String ERROR_PREFIX = "[ERROR] ";

    private final Lotto winningLotto;
    private final int bonusNumber;

    public NumDataLotto(Lotto winningLotto, int bonusNumber) {
        validateBonusNumber(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningLotto, int bonusNumber) {
        validateRange(bonusNumber);
        validateDuplicateWithWinningNumbers(winningLotto, bonusNumber);
    }

    private void validateRange(int bonusNumber) {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 " + MIN_NUMBER + "부터 " + MAX_NUMBER + " 사이의 숫자여야 합니다.");
        }
    }

    private void validateDuplicateWithWinningNumbers(Lotto winningLotto, int bonusNumber) {
        List<Integer> numbers = winningLotto.getNumbers();

        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    /**
     * 구매한 로또와 당첨 번호를 비교하여 일치하는 번호의 개수를 반환합니다.
     */
    public int countMatchingNumbers(Lotto purchasedLotto) {
        List<Integer> purchasedNumbers = purchasedLotto.getNumbers();
        List<Integer> winningNumbers = winningLotto.getNumbers();

        int matchCount = 0;
        for (int purchasedNumber : purchasedNumbers) {
            if (winningNumbers.contains(purchasedNumber)) {
                matchCount++;
            }
        }
        return matchCount;
    }

    /**
     * 구매한 로또가 보너스 번호와 일치하는지 여부를 반환합니다.
     */
    public boolean isBonusMatch(Lotto purchasedLotto) {
        List<Integer> purchasedNumbers = purchasedLotto.getNumbers();

        return purchasedNumbers.contains(bonusNumber);
    }

    // 최종 통계 계산을 위해 Rank Enum과 협력하여 등수를 반환합니다.
    public Rank match(Lotto purchasedLotto) {
        int matchCount = countMatchingNumbers(purchasedLotto);
        boolean isBonusMatch = isBonusMatch(purchasedLotto);

        return Rank.valueOf(matchCount, isBonusMatch);
    }

    // Getters (Application에서 값 확인용)
    public Lotto getWinningLotto() {
        return winningLotto;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}