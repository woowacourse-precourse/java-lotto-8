package lotto.validator;

import static lotto.constants.LottoConstant.LOTTO_NUMBER_COUNT;
import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;
import static lotto.exception.LottoErrorMessage.DUPLICATED_LOTTO_NUMBER;
import static lotto.exception.LottoErrorMessage.INVALID_LOTTO_SIZE;
import static lotto.exception.LottoErrorMessage.INVALID_UNIT_OF_MONEY;
import static lotto.exception.LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE;
import static lotto.exception.LottoErrorMessage.TOO_LITTLE_MONEY;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class LottoValidator {
    public static void validateRangeOfLottoNumber(int input) {
        if (input > MAXIMUM_NUMBER || input < MINIMUM_NUMBER) {
            throw new IllegalArgumentException(LOTTO_NUMBER_OUT_OF_RANGE.getMessage());
        }
    }

    public static void validateRangeOfLottoNumbers(Collection<Integer> numbers) {
        numbers.forEach(LottoValidator::validateRangeOfLottoNumber);
    }

    public static void validateLottoCount(int size) {
        if (size != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(INVALID_LOTTO_SIZE.getMessage());
        }
    }

    public static void validateDuplicatedLottoNumber(Collection<Integer> lottoNumbers) {
        Set<Integer> distinctNumbers = new HashSet<>(lottoNumbers);

        if (distinctNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public static void validateDuplicatedBonusNumber(int bonusNumber, Set<Integer> winningNumbers) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException(DUPLICATED_LOTTO_NUMBER.getMessage());
        }
    }

    public static void isValidatePurchasingMoney(int money) {
        if (money < 1000) {
            throw new IllegalArgumentException(TOO_LITTLE_MONEY.getMessage());
        }
        if (money % 1000 > 0) {
            throw new IllegalArgumentException(INVALID_UNIT_OF_MONEY.getMessage());
        }
    }
}
