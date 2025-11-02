package lotto.view;

import lotto.domain.Lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoParser {
    private static final String DELIMITER = ",";
    private static final String NOT_NUMBER_ERROR = "[ERROR] 당첨 번호는 숫자여야 합니다.";

    public static List<Integer> parseWinningNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            new Lotto(numbers); // Lotto의 중복 검증, 범위 검증, 로또 개수 검증
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NOT_NUMBER_ERROR);
        }
    }
}
