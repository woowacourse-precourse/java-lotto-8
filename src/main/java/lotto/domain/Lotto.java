package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        this.numbers = Collections.unmodifiableList(copy);
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null || numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개이어야 합니다.");
        }
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < numbers.size(); i++) {
            int n = numbers.get(i);
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이이어야 합니다.");
            }
            if (!set.add(n)) {
                throw new IllegalArgumentException("[ERROR] 중복된 로또 번호가 입력되었습니다.");
            }
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}