package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Lotto {

    public static final int LOTTO_SIZE = 6;

    private final List<LottoNumber> numbers;

    public Lotto(List<Integer> rawNumbers) {
        validateCount(rawNumbers);
        validateDuplicate(rawNumbers);

        this.numbers = rawNumbers.stream()
                .map(LottoNumber::of)
                .sorted()
                .collect(Collectors.toUnmodifiableList());
    }

    private void validateCount(List<Integer> rawNumbers) {
        if (rawNumbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> rawNumbers) {
        if (new HashSet<>(rawNumbers).size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public boolean contains(LottoNumber number) {
        return numbers.contains(number);
    }

    public List<Integer> toList() {
        return numbers.stream()
                .map(LottoNumber::value)
                .collect(Collectors.toUnmodifiableList());
    }
}
