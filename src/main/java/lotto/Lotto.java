package lotto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(sorted(numbers));
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        final Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != 6)
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        for (int n : numbers) {
            if (n < 1 || n > 45)
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 범위여야 합니다.");
        }
    }

    private List<Integer> sorted(List<Integer> list) {
        final List<Integer> copy = new ArrayList<>(list);
        copy.sort(Integer::compareTo);
        return copy;
    }

    List<Integer> getNumbers() {
        return numbers;
    }

    boolean containsNumber(int number) {
        return numbers.contains(number);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
