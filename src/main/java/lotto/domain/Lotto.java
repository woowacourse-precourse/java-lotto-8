package lotto.domain;

import java.util.Collections;
import java.util.List;
import java.util.Set;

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
        long distinct = numbers.stream().distinct().count();
        if (distinct != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
        boolean outOfRange = numbers.stream().anyMatch(n -> n <1 || n >45);
        if (outOfRange) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
        }
    }

    public List<Integer> numbers() {
        return Collections.unmodifiableList(numbers);
    }

    public int countMatches(Set<Integer> winning) {
        int cnt = 0;
        for (int n : numbers) {
            if (winning.contains(n)) {
                cnt++;
            }
        }
        return cnt;
    }

    public boolean contains(int n) {
        return numbers.contains(n);
    }
}
