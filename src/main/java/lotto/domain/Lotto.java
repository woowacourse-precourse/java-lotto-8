package lotto.domain;

import java.util.*;

public class Lotto {

    // 상수
    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateNotNull(numbers);
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicates(numbers);
        this.numbers = toSortedUnmodifiable(numbers);
    }

    // --- 검증 로직 ---

    private void validateNotNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 로또 번호 목록이 null일 수 없다.");
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + LOTTO_SIZE + "개여야 한다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN_NUMBER + "부터 " + MAX_NUMBER + " 사이여야 한다.");
            }
        }
    }

    private void validateDuplicates(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없다.");
        }
    }

    // --- 정렬 & 불변 보관 ---

    private List<Integer> toSortedUnmodifiable(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    // --- 조회 ---

    public List<Integer> getNumbers() {
        return numbers;
    }
}
