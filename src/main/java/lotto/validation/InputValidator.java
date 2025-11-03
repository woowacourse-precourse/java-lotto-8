package lotto.validation;


import lotto.service.LottoService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputValidator {

    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final String NOT_A_NUMBER = "숫자만 입력 가능합니다.";
    private static final String INVALID_AMOUNT_UNIT = "구입 금액은 1,000원 단위여야 합니다.";
    private static final String AMOUNT_TOO_LOW = "구입 금액은 1,000원 이상이어야 합니다.";
    private static final String NOT_A_NUMBER_LIST = "숫자가 아닌 값이 포함되어 있거나 쉼표 구분이 잘못되었습니다.";
    private static final String INVALID_NUMBER_RANGE = "로또 번호는 1부터 45 사이의 숫자여야 합니다.";

    public static int validatePurchaseAmount(String input) {
        int amount = validateNumeric(input);
        if (amount < LottoService.LOTTO_PRICE) {
            throw new IllegalArgumentException(ERROR_PREFIX + AMOUNT_TOO_LOW);
        }
        if (amount % LottoService.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + INVALID_AMOUNT_UNIT);
        }
        return amount;
    }

    public static List<Integer> validateWinningNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + NOT_A_NUMBER_LIST, e);
        }
    }

    public static int validateBonusNumber(String input) {
        int number = validateNumeric(input);
        validateNumberRange(number);
        return number;
    }

    public static void validateNumberRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException(ERROR_PREFIX + INVALID_NUMBER_RANGE);
        }
    }

    private static int validateNumeric(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(ERROR_PREFIX + NOT_A_NUMBER);
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + NOT_A_NUMBER, e);
        }
    }
}
