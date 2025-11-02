package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    // 번호 6개를 받아 검증 후 내부에 보관.
    public Lotto(List<Integer> numbers) {
        List<Integer> sorted = new ArrayList<>(numbers);
        Collections.sort(sorted);
        this.numbers = List.copyOf(sorted);
    }

    public List<Integer> numbers() {
        return numbers;
    }
}
