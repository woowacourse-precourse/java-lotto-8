package lotto.input;

import lotto.common.ErrorMessage;
import lotto.common.Prompt;

import java.util.List;

public class BonusNumberStrategy implements InputStrategy<Integer>{

    private static final int MAX_NUMBER = 45;
    private static final int MIN_NUMBER = 1;

    private final List<Integer> winningNumbers;

    public BonusNumberStrategy(List<Integer> winningNumbers) {
        this.winningNumbers = winningNumbers;
    }

    @Override
    public String prompt() {
        return Prompt.INPUT_BONUS_NUMBERS.getMessage();
    }

    @Override
    public Integer parseInput(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_BONUS_NUMBER_FORMAT.getMessage());
        }
    }

    @Override
    public void validate(Integer bonusNumber) {
        if(winningNumbers.contains(bonusNumber)){
            throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATED.getMessage());
        }
        if (bonusNumber < MIN_NUMBER || bonusNumber>MAX_NUMBER){
            throw new IllegalArgumentException(ErrorMessage.BONUS_RANGE.getMessage());
        }
    }
}
