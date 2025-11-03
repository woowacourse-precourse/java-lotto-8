package lotto;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;
    private static final String ERROR_PREFIX = "[ERROR] ";

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
    }

    // (1) 번호 개수 검증 (기존 코드)
    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 6개여야 합니다.");
        }
    }

    // (2) 번호 범위 검증
    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            validateSingleNumberRange(number);
        }
    }

    // 함수 길이 15라인 미만 유지 (단일 번호 검증 분리)
    private void validateSingleNumberRange(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    // (3) 번호 중복 검증
    private void validateDuplication(List<Integer> numbers) {
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ERROR_PREFIX + "로또 번호에 중복된 숫자가 포함되어 있습니다.");
        }
    }

    // 로또 번호 조회를 위한 Getter (출력 및 당첨 확인에 사용)
    public List<Integer> getNumbers() {
        // 불변성을 위해 Collections.unmodifiableList로 감싸서 반환
        return Collections.unmodifiableList(numbers);
    }
}