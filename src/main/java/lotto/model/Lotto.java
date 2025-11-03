package lotto.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers == null) throw new IllegalArgumentException("[ERROR] 로또 번호가 없습니다.");
        if (numbers.size() != 6) throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        Set<Integer> uniq = new HashSet<>(numbers);
        if (uniq.size() != 6) throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        for (int n : numbers) {
            if (n < 1 || n > 45) throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public List<Integer> numbers() {
        return new ArrayList<>(numbers); // 방어 복사
    }
}


