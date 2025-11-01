package lotto.domain.entity;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.vo.LottoNumber;
import lotto.exception.ErrorCode;
import lotto.exception.InvalidInputException;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_NUMBER_COUNT);
        }

        for (Integer num : numbers) {
            new LottoNumber(num);
        }

        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_DUPLICATE);
        }
    }

    public List<Integer> numbers() {
        return Collections.unmodifiableList(numbers);
    }
}
