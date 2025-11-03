package lotto.domain;

import static lotto.constant.ErrorMessage.OUT_OF_RANGE_NUMBER;

import lotto.constant.LottoPolicy;
import lotto.util.NumberUtils;

public class BonusNumber {

    private final int value;

    public static BonusNumber of(String input) {
        int num = NumberUtils.parsePositiveInt(input);
        validateRange(num);
        return new BonusNumber(num);
    }

    private BonusNumber(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    private static void validateRange(int num) {
        if (num < LottoPolicy.MIN_NUMBER || num > LottoPolicy.MAX_NUMBER) {
            throw new IllegalArgumentException(
                    OUT_OF_RANGE_NUMBER.getMessage(LottoPolicy.MIN_NUMBER, LottoPolicy.MAX_NUMBER));
        }
    }
}
