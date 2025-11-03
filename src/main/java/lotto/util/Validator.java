package lotto.util;

import lotto.constants.ErrorMessage;
import lotto.constants.LottoConstants;

import java.util.Arrays;
import java.util.List;

public final class Validator {
    private Validator() {}

    // 입력받은 구매 금액에 대한 유효성 검사
    public static Integer validatePurchageAmount(String input) {
        int amount = parseInteger(input);
        validateAmountMinimum(amount);
        validateAmountUnit(amount);
        return amount;
    }

    // 정수인지 확인
    private static int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_NUMBER.getMessage());
        }
    }

    // 1000 이상인지 확인
    private static void validateAmountMinimum(int amount) {
        if (amount < LottoConstants.LOTTO_PRICE) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHACE_AMOUNT_MIN.getMessage());
        }
    }

    // 1000으로 나눠떨어지는지 확인
    private static void validateAmountUnit(int amount) {
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PURCHACE_AMOUNT_UNIT.getMessage());
        }
    }

    // 입력받은 당첨 번호 유효성 검사
    public static List<Integer> validateWinningNumbers(String input) {
        String[] numberStrings = input.split(LottoConstants.COMMA_DELIMITER);
        validateWinningNumberFormat(numberStrings);

        return Arrays.stream(numberStrings)
                .map(String::trim)
                .map(Validator::parseAndValidateNumberRange)
                .toList();
    }

    // 당첨 번호 개수가 6개인지 확인
    private static void validateWinningNumberFormat(String[] numberStrings) {
        if (numberStrings.length != LottoConstants.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WINNING_NUMBER_FORMAT.getMessage());
        }
    }

    // 당첨 번호가 1~45 사이의 정수인지 확인
    private static int parseAndValidateNumberRange(String input) {
        int number = parseInteger(input);
        validateNumberRange(number);
        return number;
    }

    // 정수가 1~45 사이의 값인지 확인
    private static void validateNumberRange(int number) {
        if (number < LottoConstants.LOTTO_NUMBER_MIN || number > LottoConstants.LOTTO_NUMBER_MAX) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOTTO_NUMBER_RANGE.getMessage());
        }
    }

    //보너스 번호에 대한 유효성 검사 - 1~45 사이 정수인지 확인
    public static int validateBonusNumber(String input) {
        return parseAndValidateNumberRange(input.trim());
    }
}
