package lotto.model;

import lotto.model.constants.LottoConstants;
import lotto.model.exception.ErrorType;

import java.util.*;
import java.util.stream.Collectors;

public class WinningNumber {

    private static final String MATCH_REGEX = "^[0-9,]+$";

    private List<Integer> winningNumbers;

    public WinningNumber(String winningNumbers){

        validateIsEmpty(winningNumbers);
        validateInputFormat(winningNumbers);
        validateIsStartOrEndWithComma(winningNumbers);

        String[] numbers = winningNumbers.split(LottoConstants.NUMBER_SPLITER);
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
        if (numbers.size() != LottoConstants.LOTTO_NUMBER_COUNT){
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
            if (number < LottoConstants.START_NUMBER || number > LottoConstants.END_NUMBER){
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
        if (input.startsWith(LottoConstants.NUMBER_SPLITER) || input.endsWith(LottoConstants.NUMBER_SPLITER)){
            throw new IllegalArgumentException(ErrorType.INVALID_WINNING_NUMBERS_START_OR_END_FORMAT.getMessage());
        }
    }

}
