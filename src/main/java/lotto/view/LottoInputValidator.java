package lotto.view;

import java.util.Set;
import lotto.exception.ErrorMessage;

public class LottoInputValidator {

    public void validateAmount(int amount) {
        if (amount < 1000
            || amount % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT.getMessage());
        }
    }

    public void validateMainWinningNumber(Set<Integer> number) {
        if(number.size() != 6){
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_NUMBER.getMessage());
        }
        number.forEach(LottoInputValidator::validLottoNumberRange);
    }

    public void validateBonusWinningNumber(Set<Integer> mainNumber, int bonusWinningNumber) {
        validLottoNumberRange(bonusWinningNumber);
        if(mainNumber.contains(bonusWinningNumber)){
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_NUMBER.getMessage());
        }
    }

    private static void validLottoNumberRange(int number) {
        if (number > 45 || number < 1) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_NUMBER.getMessage());
        }
    }
}
