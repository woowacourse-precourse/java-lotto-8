package lotto.Model;

import java.util.*;
import java.util.stream.Collectors;

public class WinningNumber {

    private static final String NUMBER_SPLITER = ",";
    private static final int NUMBERS_SIZE = 6;
    private static final String MATCH_REGEX = "^[0-9,]+$";

    private static final int START_NUMBER = 1;
    private static final int END_NUMBER = 45;


    private List<Integer> winningNumbers;

    public WinningNumber(String winningNumbers){

        validateIsEmpty(winningNumbers);
        validateInputFormat(winningNumbers);
        validateIsStartOrEndWithComma(winningNumbers);

        String[] numbers = winningNumbers.split(NUMBER_SPLITER);
        this.winningNumbers = Arrays.stream(numbers)
                                    .map(Integer::parseInt)
                                    .collect(Collectors.toList());

        validateWinningNumberCount(this.winningNumbers);
        validateNumberRange(this.winningNumbers);
        validateDuplicatedNumbers(this.winningNumbers);

    }

    public List<Integer> getWinningNumbers(){
        return this.winningNumbers;
    }

    private void validateIsEmpty(String input){
        if (input.isBlank()){
            throw new IllegalArgumentException(ErrorType.EMPTY_WINNING_NUMBERS.getMessage());
        }
    }

    private void validateWinningNumberCount(List<Integer> numbers){
        if (numbers.size() != NUMBERS_SIZE){
            throw new IllegalArgumentException(ErrorType.INVALID_COUNT_WINNING_NUMBERS.getMessage());
        }
    }

    private void validateInputFormat(String input){
        if (!input.matches(MATCH_REGEX)){
            throw new IllegalArgumentException(ErrorType.INVALID_WINNING_NUMBERS_FORMAT.getMessage());
        }
    }

    private void validateNumberRange(List<Integer> numbers){
        for (int number : numbers){
            if (number < START_NUMBER || number > END_NUMBER){
                throw new IllegalArgumentException(ErrorType.INVALID_WINNING_NUMBERS_RANGE.getMessage());
            }
        }
    }

    private void validateDuplicatedNumbers(List<Integer> numbers){
        Set<Integer> noDupNumbers = new HashSet<>(numbers);

        if (numbers.size() != noDupNumbers.size()){
            throw new IllegalArgumentException(ErrorType.DUPLICATED_WINNING_NUMBERS.getMessage());
        }
    }

    private void validateIsStartOrEndWithComma(String input){
        if (input.startsWith(NUMBER_SPLITER) || input.endsWith(NUMBER_SPLITER)){
            throw new IllegalArgumentException(ErrorType.INVALID_WINNING_NUMBERS_START_OR_END_FORMAT.getMessage());
        }
    }

}
