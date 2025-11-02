package lotto.domain.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private static final int REQUIRED_SIZE = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    private static final String MSG_RANGE = "로또 번호는 1부터 45 사이여야 합니다.";
    private static final String MSG_DUPLICATE = "로또 번호는 중복될 수 없습니다.";
    private static final String MSG_SIZE = "로또 번호는 6개여야 합니다.";

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toValidatedImmutableSorted(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException(MSG_SIZE);
        }
    }

    /**
     * 생성 인자로 전달된 번호 목록에 대해:
     * 1) 각 번호가 1~45 범위인지 검사
     * 2) 중복 금지 검사
     * 3) 오름차순 정렬
     * 4) 불변 리스트로 고정(List.copyOf)
     */
    private List<Integer> toValidatedImmutableSorted(List<Integer> source) {
        List<Integer> copy = new ArrayList<>(source);
        Set<Integer> seen = new HashSet<>();

        for (Integer n : copy) {
            requireInRange(n);
            if (!seen.add(n)) {
                throw new IllegalArgumentException(MSG_DUPLICATE);
            }
        }

        copy.sort(Comparator.naturalOrder());
        return List.copyOf(copy);
    }

    private void requireInRange(Integer n) {
        if (n == null || n < MIN || n > MAX) {
            throw new IllegalArgumentException(MSG_RANGE);
        }
    }

    /**
     * 읽기 전용 뷰(불변 리스트) 반환.
     * 내부 상태는 List.copyOf로 이미 불변이므로 그대로 반환해도 외부 수정 불가.
     */
    public List<Integer> numbersView() {
        return numbers;
    }
}
