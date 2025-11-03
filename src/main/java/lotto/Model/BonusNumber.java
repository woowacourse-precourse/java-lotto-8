package lotto.Model;

import java.util.List;

public class BonusNumber {

    private static final int START_NUMBER = 1;
    private static final int END_NUMBER = 45;

    private static final String NUMBER_REGEX = "\\d+";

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
        if (!number.matches(NUMBER_REGEX)){
            throw new IllegalArgumentException(ErrorType.INVALID_BONUS_NUMBER_FORMAT.getMessage());
        }
    }

    private void validateNumberRange(){
        if (this.bonusNumber < START_NUMBER || this.bonusNumber > END_NUMBER){
            throw new IllegalArgumentException(ErrorType.INVALID_BONUS_NUMBER_RANGE.getMessage());
        }
    }

    public void validateIsDuplicatedWithWinningNumbers(List<Integer> winningNumbers){
        if (winningNumbers.contains(this.bonusNumber)){
            throw new IllegalArgumentException(ErrorType.DUPLICATED_BONUS_NUMBER_WITH_WINNING_NUMBER.getMessage());
        }
    }

}
