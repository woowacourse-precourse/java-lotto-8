package lotto.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputValidator {
    private static final String NUMBER_REGEX = "^-?[0-9]+$";
    private static final int LOTTO_PRICE = 1000;
    private static final String BLANK_REGEX = ".*\\s+.*";
    private static final String LOTTO_RANGE = "^(?:[1-9]|[1-3][0-9]|4[0-5])$";
    private static final String SPLIT_REGEX = ",";

    private InputValidator() {
    }

    public static void validatePurchase(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 금액 입력이 비어있습니다.");
        }

        if (!value.matches(NUMBER_REGEX)) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자만 입력할 수 있습니다.");
        }

        if (Long.parseLong(value) % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액이 1000원 단위로 떨어지지 않습니다.");
        }
    }

    public static long parsePurchaseAmount(String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 입력 금액이 너무 커서 처리할 수 없습니다.");
        }
    }

    public static void validateNumber(String value, String type) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] " + type + "번호가 비어있습니다.");
        }

        if (value.matches(BLANK_REGEX)) {
            throw new IllegalArgumentException("[ERROR] " + type + "번호에 공백이 들어갈 수 없습니다.");
        }

        if (!value.matches(LOTTO_RANGE)) {
            throw new IllegalArgumentException("[ERROR] " + type + "번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public static void validateDuplicateLottoWinningNumbers(List<Integer> values) {
        Set<Integer> unique = new HashSet<>(values);

        if (unique.size() != values.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }

        if (unique.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public static List<Integer> parseNumbers(String input) {
        try {
            return Arrays.stream(input.split(SPLIT_REGEX))
                    .map(String::trim)
                    .peek(n -> validateNumber(n, "당첨"))
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자 이외의 값이 포함되어 있습니다.");
        }
    }

    public static void validateDuplicateBonusNumber(List<Integer> lottoNumber, Integer bonusNumber) {
        if (lottoNumber.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public static Integer parseBonusNumber(String value) {
        return Integer.parseInt(value);
    }
}
