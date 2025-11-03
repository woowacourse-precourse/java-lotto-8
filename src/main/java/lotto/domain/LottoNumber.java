package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;

import java.util.Objects;

public class LottoNumber {
    private final int number;

    private LottoNumber(int number) {
        validateRange(number);
        this.number = number;
    }

    public static LottoNumber from(int number) {
        return new LottoNumber(number);
    }

    private void validateRange(int number) {
        if (isNotInRange(number)) {
            throw new IllegalArgumentException(
                    LottoMessages.lottoNumberRangeError(
                            LottoRules.MIN_NUMBER,
                            LottoRules.MAX_NUMBER)
            );
        }
    }

    private static boolean isNotInRange(int number) {
        return number < LottoRules.MIN_NUMBER || number > LottoRules.MAX_NUMBER;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LottoNumber that = (LottoNumber) o;
        return number == that.number;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }
}
