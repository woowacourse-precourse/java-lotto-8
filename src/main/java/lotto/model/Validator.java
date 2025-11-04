package lotto.model;

import static lotto.model.Constants.DELIMITER;
import static lotto.model.Constants.LOTTO_END;
import static lotto.model.Constants.LOTTO_LIMIT_COUNT;
import static lotto.model.Constants.LOTTO_START;
import static lotto.model.Constants.NEGATIVE_DIGIT;
import static lotto.model.Constants.UNIT_WON;
import static lotto.model.Constants.ZERO;
import static lotto.model.ErrorMessage.NUMBER_NOT_DUPLICATE;
import static lotto.model.ErrorMessage.NUMBER_ONLY_SIX;
import static lotto.model.ErrorMessage.ONE_BETWEEN_FORTY_FIVE;
import static lotto.model.ErrorMessage.PURCHASE_NOT_NEGATIVE_DIGIT;
import static lotto.model.ErrorMessage.PURCHASE_ONLY_DIGIT;
import static lotto.model.ErrorMessage.PURCHASE_SEPARATE_UNIT_WON;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Validator {

    public int purchaseAmount(String purchaseAmount) {
        int digitPurchaseAmount = isDigit(purchaseAmount);
        isThousandUnit(digitPurchaseAmount);
        isNotZeroOrNegative(digitPurchaseAmount);

        return digitPurchaseAmount;
    }

    public List<Integer> winningNumber(String winningNumber) {
        String[] split = canSeparate(winningNumber);
        List<Integer> digit = isAllDigit(split);
        isNotDuplicate(digit);
        isOnlySixCount(digit);

        for (Integer number : digit) {
            isOverRange(number);
        }

        return digit;
    }

    private void isOnlySixCount(List<Integer> digit) {
        if (digit.size() != LOTTO_LIMIT_COUNT) {
            throw new IllegalArgumentException(NUMBER_ONLY_SIX);
        }
    }


    public int bonusNumber(List<Integer> winningNumber, String inputBonusNumber) {
        int bonusNumber = isDigit(inputBonusNumber);
        isContainsNumber(winningNumber, bonusNumber);
        isOverRange(bonusNumber);

        return bonusNumber;
    }

    private void isContainsNumber(List<Integer> winningNumber, int bonusNumber) {
        if (winningNumber.contains(bonusNumber)) {
            throw new IllegalArgumentException(NUMBER_NOT_DUPLICATE);
        }
    }

    private void isOverRange(int number) {
        if (number < LOTTO_START || number > LOTTO_END) {
            throw new IllegalArgumentException(ONE_BETWEEN_FORTY_FIVE);
        }
    }

    private void isNotDuplicate(List<Integer> digit) {
        Set<Integer> deduplication = new HashSet<>(digit);
        if (digit.size() != deduplication.size()) {
            throw new IllegalArgumentException(NUMBER_NOT_DUPLICATE);
        }
    }

    private List<Integer> isAllDigit(String[] split) {
        return Arrays.stream(split)
                .map(this::isDigit)
                .collect(Collectors.toList());
    }

    private String[] canSeparate(String winningNumber) {
        return winningNumber.split(DELIMITER, NEGATIVE_DIGIT);

    }

    private void isNotZeroOrNegative(int digitPurchaseAmount) {
        if (digitPurchaseAmount <= ZERO) {
            throw new IllegalArgumentException(PURCHASE_NOT_NEGATIVE_DIGIT);
        }
    }

    private int isDigit(String purchaseAmount) {
        try {
            return Integer.parseInt(purchaseAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_ONLY_DIGIT);
        }
    }

    private void isThousandUnit(int purchaseAmount) {
        if (purchaseAmount % UNIT_WON != ZERO) {
            throw new IllegalArgumentException(PURCHASE_SEPARATE_UNIT_WON);
        }
    }
}
