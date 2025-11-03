package lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        this.numbers = sortedNumbers;

    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        InputValidator.checkDuplicate(numbers);
    }


    public List<Integer> getNumbers() {
        return numbers;
    }
    @Override
    public String toString() {
        return numbers.toString();
    }


}
