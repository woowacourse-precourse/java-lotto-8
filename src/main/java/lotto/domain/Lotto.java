package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Lotto {
    private final Set<LottoNumber> numbers;

    private Lotto(Set<LottoNumber> numbers) {
        validate(numbers);
        this.numbers = new HashSet<>(numbers);
    }

    public static Lotto of(Set<LottoNumber> numbers) {
        return new Lotto(numbers);
    }

    public static Lotto of(List<Integer> numbers) {
        Set<LottoNumber> lottoNumbers = numbers.stream()
                .map(LottoNumber::from)
                .collect(Collectors.toSet());
        return new Lotto(lottoNumbers);
    }

    private void validate(Set<LottoNumber> numbers) {
        if (isNotSize(numbers)) {
            throw new IllegalArgumentException(LottoMessages.lottoNumberCountError(LottoRules.LOTTO_NUMBER_SIZE));
        }
    }

    private static boolean isNotSize(Set<LottoNumber> numbers) {
        return numbers.size() != LottoRules.LOTTO_NUMBER_SIZE;
    }

    // TODO: 추가 기능 구현
}
