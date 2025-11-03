package lotto;

import java.util.Collections;
import java.util.List;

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
        if (hasDuplicates(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
        }
        if (isOutOfRange(numbers)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private boolean hasDuplicates(List<Integer> numbers) {
        return numbers.stream()
                .distinct()
                .count() != numbers.size();
    }

    private boolean isOutOfRange(List<Integer> numbers) {
        return numbers.stream()
                .anyMatch(number -> number < 1 || number > 45);
    }

    // --- 추가된 기능 ---

    /**
     * 로또 번호를 오름차순으로 정렬된 새 리스트로 반환합니다.
     *
     * @return 정렬된 로또 번호 리스트
     */
    public List<Integer> getSortedNumbers() {
        // 원본 리스트(this.numbers)는 final이므로 수정하지 않고,
        // 정렬된 새 리스트를 생성하여 반환합니다.
        List<Integer> sortedList = numbers.stream()
                .sorted()
                .toList();
        return Collections.unmodifiableList(sortedList);
    }

    /**
     * 이 로또가 특정 번호를 포함하는지 확인합니다.
     *
     * @param number 확인할 번호
     * @return 포함 여부 (true/false)
     */
    public boolean containsNumber(int number) {
        return numbers.contains(number);
    }
}