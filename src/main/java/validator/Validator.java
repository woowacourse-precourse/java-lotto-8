package validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import constant.Constant;

public class Validator {
    private static final int LOTTO_PRICE = 1000;
    private static final int SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    public static void validatePurchaseAmount(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(Constant.ErrorConstants.PURCHASE_THOUSAND_ERROR);
        }
        if (amount <= 0) {
            throw new IllegalArgumentException(Constant.ErrorConstants.PURCHASE_AMOUNT_MIN_ERROR);
        }
    }
    public static void validateWinningNumbers(List<Integer> nums) {
        if (nums.size() != SIZE)
            throw new IllegalArgumentException(Constant.ErrorConstants.INVALID_LOTTO_NUMBER_COUNT_ERROR);
        if (new HashSet<>(nums).size() != SIZE)
            throw new IllegalArgumentException(Constant.ErrorConstants.ERROR_DUPLICATE_LOTTO_NUMBER);

        for (int n : nums)
            if (n < MIN || n > MAX)
                throw new IllegalArgumentException(Constant.ErrorConstants.NUMBER_RANGE_ERROR);
    }
    public static void validateBonusNumber(int bonus, Set<Integer> winningNumbers) {
        if (bonus < MIN || bonus > MAX)
            throw new IllegalArgumentException(Constant.ErrorConstants.NUMBER_RANGE_ERROR);
        if (winningNumbers.contains(bonus))
            throw new IllegalArgumentException(Constant.ErrorConstants.ERROR_DUPLICATE_LOTTO_NUMBER);
    }
}
