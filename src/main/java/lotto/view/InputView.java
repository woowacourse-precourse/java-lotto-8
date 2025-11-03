package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.strategy.InputStrategy;

import java.util.*;

import static lotto.enums.ErrorMessages.*;
import static lotto.enums.InfoMessages.*;

public class InputView {

    public static final Long UNIT = 1_000L;
    private final InputStrategy strategy;

    public InputView(InputStrategy strategy) {
        this.strategy = strategy;
    }

    public String readLine() {
        return Console.readLine();
    }


    public long getPurchaseAmount() {
        System.out.println(REQUEST_PURCHASE_AMOUNT.getMessage());
        String rawAmount = strategy.getPurchaseAmount();
        validateAmountRange(rawAmount);
        long amount = parseLong(rawAmount);
        return validateAmountUnit(amount);
    }

    private long parseLong(String rawAmount) {
        try {
            return Long.parseLong(rawAmount.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
        }
    }

    private void validateAmountRange(String rawAmount) {
        String trimmed = rawAmount.trim();
        if (trimmed.isEmpty() || !trimmed.chars().allMatch(Character::isDigit)) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_NOT_NUMBER.getMessage());
        }
        if (trimmed.length() >= 10) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_RANGE_ERROR.getMessage());
        }
    }

    private long validateAmountUnit(long amount) {
        if (amount % UNIT != 0) {
            throw new IllegalArgumentException(UNITS_OF_LOTTO.getMessage());
        }
        return amount;
    }

    public List<Integer> getWinningNumbers() {
        System.out.println(REQUEST_WINNING_NUMBERS.getMessage());
        String input = strategy.getWinningNumbers();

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
            return Integer.parseInt(lottoNumber.trim());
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

    public int getBonusNumber() {
        System.out.println();
        System.out.println(REQUEST_BONUS_NUMBER.getMessage());
        String input = strategy.getBonusNumber();

        Integer bonusNumber = parseInt(input);
        validateRanges(List.of(bonusNumber));
        return bonusNumber;
    }

}
