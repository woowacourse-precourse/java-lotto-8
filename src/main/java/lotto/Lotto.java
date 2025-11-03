package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toSortedUnmodifiable(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
    private List<Integer> toSortedUnmodifiable(List<Integer> input) {
        List<Integer> copy = new ArrayList<>(input); // 방어적 복사
        Collections.sort(copy);                      // 오름차순 정렬
        return List.copyOf(copy);                    // 불변 리스트
    }

    public List<Integer> numbers() {
        return numbers;
    }

}
