package lotto.model;

import java.util.Collections;
import java.util.HashSet;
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

        // copy 해도 동일한 검증을 수행하도록 함.
        validateRange(numbers);
        validateDuplication(numbers);
    }

    // TODO: 추가 기능 구현

    // [기능 2-3] 로또 번호 유효성 검증 (범위, 중복) 및 정렬
    // 입력 리스트를 복사한 후 정렬하는 방법으로 수정
    public static Lotto from(List<Integer> numbers) {
        validateRange(numbers);
        validateDuplication(numbers);
        List<Integer> copy = new java.util.ArrayList<>(numbers); //복사본 생성
        Collections.sort(copy);
        return new Lotto(copy);
    }

    private static void validateRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    private static void validateDuplication(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    // [기능 2-3] 로또 번호 접근 메서드 (불변 리스트로 반환)
    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

}
