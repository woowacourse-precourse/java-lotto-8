package lotto;

import java.util.List;

public class RankDataLotto {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final String ERROR_PREFIX = "[ERROR] ";

    private final Lotto winningLotto;
    private final int bonusNumber;

    public RankDataLotto(Lotto winningLotto, int bonusNumber) {
        validateBonusNumber(winningLotto, bonusNumber);
        this.winningLotto = winningLotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(Lotto winningLotto, int bonusNumber) {
        validateRange(bonusNumber);
        validateDuplicateWithWinningNumbers(winningLotto, bonusNumber);
    }

    // 보너스 번호가 1~45 범위 내에 있는지 검증
    private void validateRange(int bonusNumber) {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 " + MIN_NUMBER + "부터 " + MAX_NUMBER + " 사이의 숫자여야 합니다.");
        }
    }

    // 보너스 번호가 당첨 번호 6개와 중복되는지 검증
    private void validateDuplicateWithWinningNumbers(Lotto winningLotto, int bonusNumber) {
        List<Integer> numbers = winningLotto.getNumbers();

        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_PREFIX + "보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    // TODO: 다음 단계에서 구매 로또와 일치하는 번호 개수를 계산하는 메서드가 추가됩니다.

    public List<Integer> getWinningNumbers() {
        return winningLotto.getNumbers();
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}