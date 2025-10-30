package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;

import static lotto.enums.ErrorMessages.*;

public class InputView {

    private static final Long UNIT = 1_000L;


    public String readLine() {
        return Console.readLine();
    }


    public long getPurchaseAmount(String rawAmount) {
        return validateAmountUnit(
                validateAmountRange(
                        parseLong(rawAmount)
                )
        );
    }

    private long parseLong(String rawAmount) {
        try {
            return Long.parseLong(rawAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
        }
    }

    private long validateAmountRange(long amount) {
        if (amount < 0 || amount > 9_223_372_036_854_775_000L) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_RANGE_ERROR.getMessage());
        }
        return amount;
    }

    private long validateAmountUnit(long amount) {
        if (amount % UNIT != 0) {
            throw new IllegalArgumentException(UNITS_OF_LOTTO.getMessage());
        }
        return amount;
    }

    public List<Integer> getWinningNumbers(String input) {
        String[] rawWinningNums = input.split(",", -1);
        validateBlank(rawWinningNums);
        List<Integer> winningNums = validateNumber(rawWinningNums);
        validateRanges(winningNums);
        validateDuplicate(winningNums);
        return winningNums;
    }

    private void validateDuplicate(List<Integer> winningNums) {
        Set<Integer> numbers = new HashSet<>(winningNums);
        if (numbers.size() != winningNums.size()) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_DUPLICATE.getMessage());
        }
    }

    private void validateBlank(String[] rawWinningNums) {
        Optional<String> optional = Arrays.stream(rawWinningNums)
                .map(String::trim)
                .filter(String::isBlank)
                .findAny();
        if (optional.isPresent()) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_BLANK.getMessage());
        }
    }

    private List<Integer> validateNumber(String[] rawWinningNums) {
        try {
            return Arrays.stream(rawWinningNums)
                    .map(InputView::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_INTEGER.getMessage());
        }
    }

    private static Integer parseInt(String lottoNumber) {
        try {
            return Integer.parseInt(lottoNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(WINNING_NUMBER_NOT_INTEGER.getMessage());
        }
    }

    private void validateRanges(List<Integer> winningNums) {
        Optional<Integer> optional = winningNums.stream()
                .filter(InputView::isInvalidNumber)
                .findAny();
        if (optional.isPresent()) {
            throw new IllegalArgumentException(LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    private static boolean isInvalidNumber(Integer num) {
        return num < 0 || num > 46;
    }

    public int getBonusNumber(String input) {
        Integer bonusNumber = parseInt(input);
        validateRanges(List.of(bonusNumber));
        return bonusNumber;
    }

}
