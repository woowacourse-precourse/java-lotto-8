package lotto.input;

import lotto.common.ErrorMessage;
import lotto.common.Prompt;

import java.util.Arrays;
import java.util.List;

public class WinningNumbersStrategy implements InputStrategy<List<Integer>>{

    private static final String SEPARATOR = ",";
    private static final int WINNING_NUMBER_COUNT = 6;
    private static final int MAX_NUMBER = 45;
    private static final int MIN_NUMBER = 1;

    @Override
    public String prompt() {
        return Prompt.INPUT_WINNING_NUMBERS.getMessage();
    }

    @Override
    public List<Integer> parseInput(String input) {
        return Arrays.stream(input.split(SEPARATOR))
                .map(this::parseIntOrThrow)
                .toList();
    }

    private int parseIntOrThrow(String input){
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
        }
    }

    @Override
    public void validate(List<Integer> winningNumbers) {
        if(winningNumbers.size() != WINNING_NUMBER_COUNT){
            throw new IllegalArgumentException(ErrorMessage.WINNING_COUNT.getMessage());
        }
        if(winningNumbers.stream().distinct().count() != WINNING_NUMBER_COUNT){
            throw new IllegalArgumentException(ErrorMessage.WINNING_DUPLICATED.getMessage());
        }
        for (Integer number : winningNumbers) {
            if(number < MIN_NUMBER || number > MAX_NUMBER){
                throw new IllegalArgumentException(ErrorMessage.WINNING_RANGE.getMessage());
            }
        }
    }
}
