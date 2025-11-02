package lotto.domain;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public int countSameNumbers(Set<Integer> numbers) {
        int count = 0;

        for (int number : this.numbers) {
            if (numbers.contains(number)) {
                count++;
            }
        }

        return count;
    }

    public boolean isBonusNumberContains(int number) {
        return numbers.contains(number);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (!isNumberInRange(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (!isUnique(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복이 불가능합니다.");
        }
    }

    private boolean isNumberInRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < 1 || n > 45) {
                return false;
            }
        }
        return true;
    }

    private boolean isUnique(List<Integer> numbers) {
        return new TreeSet<>(numbers).size() == 6;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
