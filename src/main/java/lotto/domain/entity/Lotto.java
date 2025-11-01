package lotto.domain.entity;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.vo.LottoNumber;
import lotto.exception.ErrorCode;
import lotto.exception.InvalidInputException;

public class Lotto {
    private final List<lotto.domain.vo.LottoNumber> numbers;

    public Lotto(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_NUMBER_COUNT);
        }

        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new InvalidInputException(ErrorCode.INVALID_LOTTO_DUPLICATE);
        }

        this.numbers = numbers.stream()
                .map(LottoNumber::new)
                .sorted(Comparator.comparingInt(LottoNumber::value))
                .collect(Collectors.toList());
    }

    public List<Integer> numbers() {
        return Collections.unmodifiableList(
                numbers.stream()
                        .map(LottoNumber::value)
                        .collect(Collectors.toList())
        );
    }
}
