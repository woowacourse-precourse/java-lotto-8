package lotto.model;

import lotto.model.constants.LottoConstants;
import lotto.model.exception.ErrorType;

import java.util.List;

public class BonusNumber {

    private int bonusNumber;

    public BonusNumber(String bonusNumber){
        validateIsEmpty(bonusNumber);
        validateIsNumeric(bonusNumber);

        this.bonusNumber = Integer.parseInt(bonusNumber);

        validateNumberRange();
    }

    public int getBonusNumber(){
        return this.bonusNumber;
    }

    private void validateIsEmpty(String number){
        if (number.isBlank()){
            throw new IllegalArgumentException(ErrorType.EMPTY_BONUS_NUMBER.getMessage());
        }
    }

    private void validateIsNumeric(String number){
        if (!number.matches(LottoConstants.NUMBER_REGEX)){
            throw new IllegalArgumentException(ErrorType.INVALID_BONUS_NUMBER_FORMAT.getMessage());
        }
    }

    private void validateNumberRange(){
        if (this.bonusNumber < LottoConstants.START_NUMBER || this.bonusNumber > LottoConstants.END_NUMBER){
            throw new IllegalArgumentException(ErrorType.INVALID_BONUS_NUMBER_RANGE.getMessage());
        }
    }

    public void validateIsDuplicatedWithWinningNumbers(List<Integer> winningNumbers){
        if (winningNumbers.contains(this.bonusNumber)){
            throw new IllegalArgumentException(ErrorType.DUPLICATED_BONUS_NUMBER_WITH_WINNING_NUMBER.getMessage());
        }
    }

}
