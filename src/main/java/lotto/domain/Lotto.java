package lotto.domain;

import java.util.List;

public class Lotto {

    private static final int MINIMUM_LOTTO_BOUNDARY = 1;
    private static final int MAXIMUM_LOTTO_BOUNDARY = 45;
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        if (numbers.stream().distinct().count() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
        }

        for (int number : numbers) {
            if (number < MINIMUM_LOTTO_BOUNDARY || number > MAXIMUM_LOTTO_BOUNDARY) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45여야 합니다.");
            }
        }
    }
}
