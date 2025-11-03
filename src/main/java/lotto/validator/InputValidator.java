package lotto.validator;

import java.util.Arrays; // import
import java.util.List; // import
import lotto.Lotto; // import
import lotto.domain.LottoConfig;

public class InputValidator {
    // --- 기존 상수 ---
    private static final String ERROR_NOT_NUMERIC = "[ERROR] 입력값이 숫자가 아닙니다.";
    private static final String ERROR_NOT_DIVISIBLE = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";
    private static final String ERROR_LESS_THAN_MINIMUM = "[ERROR] 최소 구입 금액은 1,000원입니다.";

    // --- 새 상수 ---
    private static final String ERROR_WINNING_NUMBER_FORMAT = "[ERROR] 당첨 번호는 쉼표(,)로 구분된 숫자여야 합니다.";
    private static final String ERROR_NUMBER_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    private static final String ERROR_BONUS_DUPLICATE = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";

    // --- 기존 메서드 ---
    public int validatePurchaseAmount(String input) {
        int amount = parseNumeric(input, ERROR_NOT_NUMERIC);
        validateIsDivisibleByPrice(amount);
        validateIsAboveMinimum(amount);
        return amount;
    }

    // (오류 메시지를 파라미터로 받도록 수정)
    private int parseNumeric(String input, String errorMessage) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
    // ... (validateIsDivisibleByPrice, validateIsAboveMinimum) ...
    private void validateIsDivisibleByPrice(int amount) {
        if (amount % LottoConfig.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_NOT_DIVISIBLE);
        }
    }

    private void validateIsAboveMinimum(int amount) {
        if (amount < LottoConfig.LOTTO_PRICE) {
            throw new IllegalArgumentException(ERROR_LESS_THAN_MINIMUM);
        }
    }

    // --- 새 메서드 ---
    public List<Integer> validateWinningNumbers(String input) {
        return parseNumbers(input);
    }

    private List<Integer> parseNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(part -> parseNumeric(part, ERROR_WINNING_NUMBER_FORMAT))
                    .toList();
        } catch (IllegalArgumentException e) {
            // 하위 예외를 포착하여 더 구체적인 메시지로 변환
            throw new IllegalArgumentException(ERROR_WINNING_NUMBER_FORMAT);
        }
    }

    public int validateBonusNumber(String input, Lotto winningLotto) {
        int bonusNumber = parseNumeric(input, ERROR_NOT_NUMERIC);
        validateNumberRange(bonusNumber);
        validateBonusNotDuplicate(bonusNumber, winningLotto);
        return bonusNumber;
    }

    private void validateNumberRange(int number) {
        if (number < LottoConfig.MIN_LOTTO_NUMBER || number > LottoConfig.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ERROR_NUMBER_RANGE);
        }
    }

    private void validateBonusNotDuplicate(int bonusNumber, Lotto winningLotto) {
        if (winningLotto.containsNumber(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_BONUS_DUPLICATE);
        }
    }
}