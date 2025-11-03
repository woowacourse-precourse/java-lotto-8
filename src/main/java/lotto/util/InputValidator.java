package lotto.util;

import lotto.domain.Lotto;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputValidator {

    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;

    // 구입 금액 검증
    public static void validatePurchaseAmount(String input) {
        int amount = validateIsNumeric(input, "구입 금액");
        if (amount <= 0 || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    // 당첨 번호 검증 및 Lotto 객체로 변환
    public static Lotto parseWinningNumbers(String input) {
        String[] numberStrings = input.split(",");
        List<Integer> numbers;
        try {
            numbers = Arrays.stream(numberStrings)
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
        return new Lotto(numbers);
    }

    // 보너스 번호 검증
    public static void validateBonusNumber(String input, Lotto winningNumbers) {
        int bonusNumber = validateIsNumeric(input, "보너스 번호");
        validateNumberRange(bonusNumber); // 1~45 범위 검사
        if (winningNumbers.contains(bonusNumber)) { // Lotto.contains 호출
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    // 숫자인지 검증
    private static int validateIsNumeric(String input, String type) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] " + type + "는 숫자여야 합니다.");
        }
    }

    // 1~45 범위 검증
    public static void validateNumberRange(int number) {
        if (number < LOTTO_NUMBER_MIN || number > LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}