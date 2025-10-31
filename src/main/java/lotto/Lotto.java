package lotto;

import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }


    private void sortNumbers() {
        Collections.sort(numbers);
    }

    private long countMatchNumbers(List<Integer> renderNumber) {
        return numbers.stream()
                .filter(i -> renderNumber.contains(i))
                .count();
    }


}
