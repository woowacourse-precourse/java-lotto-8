package lotto.domain;

import static lotto.LottoConstants.MAX_LOTTO_NUMBER;
import static lotto.LottoConstants.MIN_LOTTO_NUMBER;

public class BonusNumber {
    private final int value;

    public BonusNumber(int value, WinningLotto winningLotto) {
        validate(value, winningLotto);
        this.value = value;
    }

    private void validate(int value, WinningLotto winningLotto) {
        validateNumberInRange(value);
        validateBonusNumberDuplication(value, winningLotto);
    }

    public int getValue() {
        return value;
    }

    private static void validateNumberInRange(int bonusNumber) {
        if(bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER)
            throw new IllegalArgumentException(
                    String.format("[ERROR] 보너스 번호는 %d부터 %d 사이의 숫자여야 합니다.", MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER)
            );
    }

    private static void validateBonusNumberDuplication(int bonusNumber, WinningLotto winningLotto) {
        if (winningLotto.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
