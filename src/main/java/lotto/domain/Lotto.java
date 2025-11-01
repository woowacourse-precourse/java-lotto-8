package lotto.domain;

import java.util.List;

public class Lotto {
    public class ErrorMessages {
        private ErrorMessages() {}

        public static final String INVALID_LOTTO_SIZE = "[ERROR] 로또 번호는 6개여야 합니다.";
        public static final String DUPLICATED_NUMBER = "[ERROR] 로또 번호는 중복될 수 없습니다.";
        public static final String INVALID_NUMBER_RANGE = "[ERROR] 로또 번호는 1~45 사이여야 합니다.";
    }

    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_SIZE);
        }

        if (numbers.stream().distinct().count() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATED_NUMBER);
        }

        boolean hasInvalid = numbers.stream()
                .anyMatch(num -> num < MIN_NUMBER || num > MAX_NUMBER);
        if (hasInvalid) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER_RANGE);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

}
