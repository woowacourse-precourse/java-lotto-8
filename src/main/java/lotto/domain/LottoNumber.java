package lotto.domain;

import java.util.Objects;

public class LottoNumber implements Comparable<LottoNumber> {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final int number;

    private LottoNumber(String number) {
        int parsedNumber = validateString(number);
        validateNumber(parsedNumber);
        this.number = parsedNumber;
    }

    private LottoNumber(int number) {
        validateNumber(number);
        this.number = number;
    }

    private int validateString(String number) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 공백일 수 없습니다");
        }

        int parsedNumber;
        try {
            parsedNumber = Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다");
        }

        return parsedNumber;
    }

    private void validateNumber(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 까지의 번호여야 합니다");
        }
    }

    public static LottoNumber from(String number) {
        return new LottoNumber(number);
    }

    public static LottoNumber from(int number) {
        return new LottoNumber(number);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LottoNumber that = (LottoNumber) o;
        return number == that.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    @Override
    public int compareTo(LottoNumber o) {
        return this.number - o.number;
    }

    @Override
    public String toString() {
        return String.valueOf(number);
    }
}
