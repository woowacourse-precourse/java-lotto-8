package lotto.domain.model;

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

    public Lotto(List<Integer> inputNumbers) {
        List<Integer> copy = List.copyOf(inputNumbers);
        validate(copy);
        this.numbers = validateAndSort(copy);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException(MSG_SIZE);
        }
    }

    private static List<Integer> validateAndSort(List<Integer> numbers) {
        Set<Integer> seen = new HashSet<>();

        // 유효성 검사 + 중복 검사 + 정렬

        return numbers.stream()
                .peek(Lotto::requireInRange)
                .filter(n -> {
                    if (!seen.add(n)) {
                        throw new IllegalArgumentException(MSG_DUPLICATE);
                    }
                    return true;
                })
                .sorted(Comparator.naturalOrder())
                .toList();
    }

    private static void requireInRange(Integer n) {
        if (n == null || n < MIN || n > MAX) {
            throw new IllegalArgumentException(MSG_RANGE);
        }
    }

    public List<Integer> numbers() {
        return numbers;
    }
}
