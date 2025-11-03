package lotto.input;

import lotto.common.ErrorMessage;
import lotto.common.LottoConstraint;
import lotto.common.Prompt;

import java.util.Arrays;
import java.util.List;

public class WinningNumbersStrategy implements InputStrategy<List<Integer>>{

    private static final String SEPARATOR = ",";

    @Override
    public String prompt() {
        return Prompt.INPUT_WINNING_NUMBERS.getMessage();
    }

    @Override
    public List<Integer> parseInput(String input) {
        return Arrays.stream(input.split(SEPARATOR))
                .map(this::parserInt)
                .toList();
    }

    private int parserInt(String input){
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
        }
    }

    @Override
    public void validate(List<Integer> winningNumbers) {
        if(winningNumbers.size() != LottoConstraint.WINNING_NUMBER_SIZE.getValue()){
            throw new IllegalArgumentException(ErrorMessage.WINNING_COUNT.getMessage());
        }
        if(winningNumbers.stream().distinct().count() != LottoConstraint.WINNING_NUMBER_SIZE.getValue()){
            throw new IllegalArgumentException(ErrorMessage.WINNING_DUPLICATED.getMessage());
        }
        for (Integer number : winningNumbers) {
            if(number < LottoConstraint.MIN_NUMBER.getValue() || number > LottoConstraint.MAX_NUMBER.getValue()){
                throw new IllegalArgumentException(ErrorMessage.WINNING_RANGE.getMessage());
            }
        }
    }
}
