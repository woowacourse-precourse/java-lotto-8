package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.validator.LottoNumberValidator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        LottoNumberValidator.validate(numbers);
        this.numbers = new ArrayList<>(numbers);
        Collections.sort(this.numbers);
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int countMatch(Lotto other) {
        return (int) other.numbers.stream() // stream().count()는 long을 리턴함
                .filter(numbers::contains)  // number -> this.numbers.contains(number)
                .count();
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
