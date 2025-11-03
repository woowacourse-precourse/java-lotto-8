package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LottoNumber {
    private static final Map<Integer, LottoNumber> lottoNumbers = numbers();

    private final int number;

    private LottoNumber(int number) {
        this.number = number;
    }

    public static LottoNumber from(int number) {
        LottoNumber lottoNumber = lottoNumbers.get(number);
        validateRange(lottoNumber);
        return lottoNumber;
    }

    private static Map<Integer, LottoNumber> numbers() {
        return IntStream.rangeClosed(LottoRules.MIN_NUMBER, LottoRules.MAX_NUMBER)
                .boxed()
                .collect(Collectors.toUnmodifiableMap(
                        number -> number,
                        LottoNumber::new)
                );
    }

    private static void validateRange(LottoNumber number) {
        if (isBlank(number)) {
            throw new IllegalArgumentException(
                    LottoMessages.lottoNumberRangeError(
                            LottoRules.MIN_NUMBER,
                            LottoRules.MAX_NUMBER)
            );
        }
    }

    private static boolean isBlank(LottoNumber lottoNumber) {
        return lottoNumber == null;
    }

    public int number() {
        return number;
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

    @Override
    public String toString() {
        return "LottoNumber{" +
                "number=" + number +
                '}';
    }
}
