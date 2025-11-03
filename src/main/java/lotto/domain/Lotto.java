package lotto.domain;

import java.util.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        Collections.sort(numbers);
        this.numbers = List.copyOf(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null || numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        for (int n : numbers) {
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 번호는 1~45 사이의 정수 하나를 입력해야 합니다.");
            }
        }

        Set<Integer> winningNums = new HashSet<>(numbers);
        if (winningNums.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 1~45 사이의 중복되지 않은 숫자 6개를 골라야합니다.");
        }
    }

    public List<Integer> numbers() {
        return new ArrayList<>(numbers);
    }
}
