package lotto.domain;

import static lotto.global.ValidateMessage.INVALID_DUPLICATE_BONUS_NUMBER;
import static lotto.global.ValidateMessage.INVALID_NOT_NULL;
import static lotto.global.ValidateMessage.INVALID_NUMBER_RANGE;

public class WinningLotto {

    public static final int MIN_LOTTO_NUMBER = 1;
    public static final int MAX_LOTTO_NUMBER = 45;

    private final Lotto numbers;
    private final int bonusNumber;

    private WinningLotto(Lotto numbers, int bonusNumber) {
        validate(numbers);
        this.numbers = numbers;
        validateBonusNumber(bonusNumber);
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto of(Lotto numbers, int bonusNumber) {
        return new WinningLotto(numbers, bonusNumber);
    }

    public boolean isBonusNumberMatch(Lotto userLotto) {
        return userLotto.contains(bonusNumber);
    }

    public int getMatchCount(Lotto userLotto) {
        return numbers.matchCount(userLotto);
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(INVALID_NUMBER_RANGE.toString());
        }
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(INVALID_DUPLICATE_BONUS_NUMBER.toString());
        }
    }

    private void validate(Lotto numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException(INVALID_NOT_NULL.toString());
        }
    }

}
