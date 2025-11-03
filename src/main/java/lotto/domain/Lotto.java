package lotto.domain;

import lotto.constant.LottoMessages;
import lotto.constant.LottoRules;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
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

    public boolean contains(LottoNumber lottoNumber) {
        return this.numbers.contains(lottoNumber);
    }

    public int match(Lotto other) {
        return (int) this.numbers.stream()
                .filter(other::contains)
                .count();
    }

    private void validate(Set<LottoNumber> numbers) {
        if (isNotSize(numbers)) {
            throw new IllegalArgumentException(LottoMessages.lottoNumberCountError(LottoRules.LOTTO_NUMBER_SIZE));
        }
    }

    private static boolean isNotSize(Set<LottoNumber> numbers) {
        return numbers.size() != LottoRules.LOTTO_NUMBER_SIZE;
    }

    public List<Integer> toNumbers() {
        return numbers.stream()
                .map(LottoNumber::number)
                .sorted()
                .toList();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Lotto lotto = (Lotto) o;
        return Objects.equals(numbers, lotto.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
    }

    @Override
    public String toString() {
        return "Lotto{" +
                "numbers=" + numbers +
                '}';
    }
}
