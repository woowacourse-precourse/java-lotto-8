package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        checkDuplicate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
    public List<Integer> getNumbers() {
        return this.numbers;
    }

    private void checkDuplicate(List<Integer> numbers) {
        Set<Integer> exist = new HashSet<>();
        for (int num : numbers) {
            if(!exist.add(num)) {
                throw new IllegalArgumentException("[ERROR] 중복 값이 존재할 수 없습니다.");
            }
        }
    }
}
