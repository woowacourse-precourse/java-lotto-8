package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);               // 개수/중복/범위 검증
        this.numbers = toSortedImmutable(numbers); // 정렬 + 방어적 복사 + 불변
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        validateRange(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        long distinct = numbers.stream().distinct().count();
        if (distinct != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean inRange = numbers.stream().allMatch(n -> n >= 1 && n <= 45);
        if (!inRange) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private List<Integer> toSortedImmutable(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);                  // 오름차순 정렬(출력 규약)
        return Collections.unmodifiableList(copy); // 불변 리스트로 보관
    }

    public List<Integer> getNumbers() {          // 필드 추가 금지 조건 위반 아님(메서드는 추가 가능)
        return numbers;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
