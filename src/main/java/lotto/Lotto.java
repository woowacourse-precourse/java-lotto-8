package lotto;

import lotto.domain.LottoNumber;
import lotto.util.ErrorMessage;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Lotto {
    public static final int LOTTO_SIZE = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "로또 번호는 " + LOTTO_SIZE + "개여야 합니다.");
        }
        Set<Integer> unique = new TreeSet<>(numbers);
        if (unique.size() != 6) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX + "로또 번호는 중복될 수 없습니다.");
        }
        boolean invalidRange = numbers.stream().anyMatch(n -> n < LottoNumber.MIN_VALUE || n > LottoNumber.MAX_VALUE);
        if (invalidRange) {
            throw new IllegalArgumentException(ErrorMessage.PREFIX +
                    "로또 번호는 " + LottoNumber.MIN_VALUE + "부터 " + LottoNumber.MAX_VALUE + " 사이의 숫자여야 합니다.");
        }
    }

    public List<Integer> numbers() {
        return numbers;
    }
}
