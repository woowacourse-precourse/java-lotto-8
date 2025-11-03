package lotto.domain;

import java.util.List;
import lotto.domain.validator.LottoValidator;

public class Lotto {

    public static final int SIZE = 6;
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 45;
    public static final int PRICE = 1000;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        LottoValidator.validate(numbers);
        this.numbers = numbers.stream().sorted().toList();
    }

    // 리스트에 당첨 숫자가 얼마나 되는지 개수
    public int countMatched(List<Integer> winningNumbers) {
        return (int) this.numbers.stream()
                .filter(winningNumbers::contains)
                .count();
    }

    // 리스트에 해당 숫자가 포함하는지 여부
    public boolean contains(int number) {
        return this.numbers.contains(number);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Lotto)) {
            return false;
        }
        Lotto other = (Lotto) o;
        return this.numbers.equals(other.numbers);
    }

    @Override
    public int hashCode() {
        return this.numbers.hashCode();
    }


    @Override
    public String toString() {
        return numbers.toString();
    }
}
