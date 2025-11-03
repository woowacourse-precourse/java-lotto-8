package lotto.view;

import lotto.strategy.InputStrategy;

import java.util.List;

import static lotto.enums.InfoMessages.*;
import static lotto.validator.PurchaseAmountValidator.*;
import static lotto.validator.WinningNumberValidator.*;

public class InputView {

    private final InputStrategy strategy;

    public InputView(InputStrategy strategy) {
        this.strategy = strategy;
    }

    public long getPurchaseAmount() {
        System.out.println(REQUEST_PURCHASE_AMOUNT.getMessage());
        String rawAmount = strategy.getPurchaseAmount();
        validateAmountRange(rawAmount);
        long amount = parseLong(rawAmount);
        return validateAmountUnit(amount);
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

    public int getBonusNumber() {
        System.out.println(REQUEST_BONUS_NUMBER.getMessage());
        String input = strategy.getBonusNumber();

        Integer bonusNumber = parseInt(input);
        validateRanges(List.of(bonusNumber));
        return bonusNumber;
    }

}
