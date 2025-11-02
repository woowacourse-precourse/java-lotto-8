package lotto;

import java.util.List;
import java.util.stream.Collectors;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        Validator.validateLotto(numbers);
        this.numbers = numbers;
    }

    @Override
    public String toString() {

        List<String> numberStrings = this.numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.toList());

        String joinedNumbers = String.join(", ", numberStrings);

        return "[" + joinedNumbers + "]";
    }

    public int countMatchingNumbers(Lotto otherLotto) {
        List<Integer> otherNumbers = otherLotto.getNumbers();
        return (int) this.numbers.stream()
                .filter(otherNumbers::contains)
                .count();
    }

    public boolean containsNumber(int number) {
        return this.numbers.contains(number);
    }

    private List<Integer> getNumbers() {
        return this.numbers;
    }
}
