package lotto.domain.lotto;

import java.util.List;

import static lotto.domain.lotto.LottoErrorMessage.INVALID_LOTTO_NUMBER_RANGE;
import static lotto.domain.lotto.LottoRole.LOTTO_NUMBER_MAX_RANGE;
import static lotto.domain.lotto.LottoRole.LOTTO_NUMBER_MIN_RANGE;

public class LottoBonusNumber {

    private final int bonusNumber;

    public LottoBonusNumber(int bonusNumber) {
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public boolean matchBonusNumberCheck(List<Integer> numbers) {
        return numbers.stream()
                .anyMatch((number) -> number == bonusNumber);
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < LOTTO_NUMBER_MIN_RANGE.get() || bonusNumber > LOTTO_NUMBER_MAX_RANGE.get()) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }
}
