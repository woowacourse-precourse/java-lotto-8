package lotto.domain;

import java.util.Objects;

public class LottoNumber {
    private static final String ERROR_INVALID_NUMBER_FORMAT = "숫자만 입력할 수 있습니다.";
    private static final String ERROR_NUMBER_OUT_OF_RANGE = "숫자는 1부터 45 범위만 가능합니다.";

    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;

    private final int number;

    private LottoNumber(int number) {
        validateRange(number);
        this.number = number;
    }

    public static LottoNumber from(int number) {
        return new LottoNumber(number);
    }

    public static LottoNumber fromInput(String numberInput) {
        try {
            int lottoNumber = Integer.parseInt(numberInput.trim());
            return from(lottoNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_INVALID_NUMBER_FORMAT, e);
        }
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LottoNumber that = (LottoNumber) o;
        return number == that.number;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(number);
    }

    private void validateRange(int number) {
        if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ERROR_NUMBER_OUT_OF_RANGE);
        }
    }
}
