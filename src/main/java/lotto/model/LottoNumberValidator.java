package lotto.model;

import java.util.List;

public class LottoNumberValidator {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    // 로또 번호 범위 검증
    public static void validateRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < MIN_NUMBER || number > MAX_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    // 로또 번호 중복 검증
    public static void validateDuplicate(List<Integer> numbers, String errorMessage) {
        if (numbers.size() != numbers.stream().distinct().count()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}