package lotto;

import java.util.Objects;

public class LottoNumber {
    private final LottoNumberType type;
    private final Integer number;
    private final static int MIN_RANGE_NUMBER = 1;
    private final static int MAX_RANGE_NUMBER = 45;

    public LottoNumber(Integer number) {
        validateNumberRange(number);
        this.type = LottoNumberType.ORDINARY_NUMBER;
        this.number = number;
    }

    public LottoNumber(LottoNumberType type, Integer number) {
        validateNumberRange(number);
        this.type = type;
        this.number = number;
    }

    private void validateNumberRange(int number) {
        if (number < MIN_RANGE_NUMBER || number > MAX_RANGE_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public Integer getNumber() {
        return number;
    }

    public LottoNumberType getType() {
        return type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof LottoNumber lottoNumber)) return false;
        return Objects.equals(this.number, lottoNumber.number);
    }

    @Override
    public String toString() {
        return this.number.toString();
    }
}
