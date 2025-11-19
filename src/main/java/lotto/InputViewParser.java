package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * InputView로부터 받은 문자열 입력을 파싱하는 클래스
 * - 당첨 번호 문자열을 정수 리스트로 변환
 * - 번호 개수, 범위, 중복 검증
 */
public class InputViewParser {

    private static final int LOTTO_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    /**
     * 쉼표(,)로 구분된 문자열을 정수 리스트로 변환
     */
    public static List<Integer> parseWinningNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            validate(numbers);
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자만 입력해 주세요.");
        }
    }

    /**
     * 번호 개수, 범위, 중복 검증 로직
     */
    private static void validate(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        if (numbers.stream().anyMatch(n -> n < MIN_NUMBER || n > MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (numbers.stream().distinct().count() != LOTTO_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }
}