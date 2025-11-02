package lotto.model;

import lotto.exception.LottoErrorType;

public record LottoNumber(int number) implements Comparable<LottoNumber> {

    public static final int LOTTO_RANGE_MAX = 45;
    public static final int LOTTO_RANGE_MIN = 1;

    public LottoNumber {
        validateNumberRange(number);
    }

    private void validateNumberRange(int number) {
        if (number < LOTTO_RANGE_MIN || number > LOTTO_RANGE_MAX) {
            throw LottoErrorType.LOTTO_NUMBER_OUT_RANGE.makeException();
        }
    }

    @Override
    public int compareTo(LottoNumber o) {
        return this.number - o.number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LottoNumber that = (LottoNumber) o;
        return number == that.number;
    }

}