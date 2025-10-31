package lotto.domain.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private static final int REQUIRED_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toValidatedImmutableSorted(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    /**
     * 1) 각 번호가 1~45 범위인지 검사
     * 2) 중복 금지 검사
     * 3) 오름차순 정렬
     * 4) 불변 리스트로 보관(List.copyOf)
     *    - 방어적 복사 보장(원본 변경 영향 X)
     *    - 외부에 그대로 노출해도 add/set 등 불가
     */
    private List<Integer> toValidatedImmutableSorted(List<Integer> source) {
        // 1. 방어적 복사
        List<Integer> copy = new ArrayList<>(source);

        // 2. 범위 / 3. 중복 검사
        Set<Integer> seen = new HashSet<>();
        for (Integer n : copy) {
            requireInRange(n);
            requireUnique(seen, n);
            seen.add(n);
        }

        // 4. 정렬
        copy.sort(Integer::compareTo);

        // 5. 불변 리스트로 고정 (내부 보관)
        return List.copyOf(copy);
    }

    private void requireInRange(Integer n) {
        if (n == null || n < MIN || n > MAX) {
            throw new IllegalArgumentException("로또 번호는 1부터 45 사이여야 합니다.");
        }
    }

    private void requireUnique(Set<Integer> seen, Integer n) {
        if (seen.contains(n)) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }
    }

    /**
     * 읽기 전용 뷰 반환.
     * - 내부는 이미 불변(List.copyOf)로 보관되므로 그대로 반환해도 안전.
     * - 외부에서 add/set 시도 시 UnsupportedOperationException 발생.
     */
    public List<Integer> numbersView() {
        return numbers;
    }
}
