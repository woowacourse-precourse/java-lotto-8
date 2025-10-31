package lotto.domain.lotto;

import java.util.List;

import static lotto.domain.lotto.LottoErrorMessage.INVALID_LOTTO_NUMBER_RANGE;

public class LottoBonusNumber {

    private final int bonusNumber;

    public LottoBonusNumber(int bonusNumber) {
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException(INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    public int getBonusNumber() {
        return bonusNumber;
    }

    public boolean matchBonusNumberCheck(List<Integer> numbers) {
        return numbers.stream()
                .anyMatch((number) -> number == bonusNumber);
    }
}
