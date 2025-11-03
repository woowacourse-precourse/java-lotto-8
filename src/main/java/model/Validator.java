package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import lotto.LottoStaticNumber;

public class Validator {
    private static final Pattern LOTTO_PATTERN = Pattern.compile("(?:[1-9]|[1-3]\\d|4[0-5])");
    private static final String NUM = "\\d+";
    private static final Pattern DIGITS_PATTERN = Pattern.compile(NUM);
    private static final Pattern FORMAT_PATTERN = Pattern.compile(
            "^\\s*" + NUM + "\\s*(?:,\\s*" + NUM + "\\s*){5}$");

    private static final int LOTTO_SIZE = 6;
    private static final int MINIMUM = 1000;
    private static final int MAXIMUM = Integer.MAX_VALUE;


    public static void validateLottoNumbers(String input) {
        nullCheck(input);
        if (!FORMAT_PATTERN.matcher(input).matches()) {
            throw new IllegalArgumentException("[ERROR] 형식이 올바르지 않습니다. 예) 1,2,3,4,5,6");
        }

        String[] parts = input.trim().split("\\s*,\\s*");

        List<Integer> numbers = new ArrayList<>(LottoStaticNumber.LOTTO_SIZE.value());
        for (String part : parts) {
            validateLottoNumber(part);
            numbers.add(Integer.parseInt(part));
        }

        validateNoDuplicateNumbers(numbers);
    }

    public static void validateNoDuplicateNumbers(List<Integer> numbers) {
        Set<Integer> seen = new HashSet<>(numbers.size());
        for (int n : numbers) {
            if (!seen.add(n)) {
                throw new IllegalArgumentException("[ERROR] 중복 번호가 있습니다: " + n);
            }
        }
    }


    public static void validateLottoNumber(String input) {
        nullCheck(input);
        String trimmed = input.trim();
        if (!LOTTO_PATTERN.matcher(trimmed).matches()) {
            throw new IllegalArgumentException("[ERROR] 1~45 범위가 아닙니다: " + input);
        }
    }

    public static void validateBonusNumber(String input, List<Integer> winningNumbers) {
        validateLottoNumber(input);
        int bonus = Integer.parseInt(input.trim());
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 중복된 숫자입니다.");
        }
    }

    public static void validateInvestMoney(String input) {
        nullCheck(input);
        String trimmed = input.trim();
        if (!DIGITS_PATTERN.matcher(trimmed).matches()) {
            throw new IllegalArgumentException("[ERROR] 입력은 숫자여야 합니다: " + input);
        }

        final long parsed;
        try {
            parsed = Long.parseLong(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 유효한 정수가 아닙니다: " + input);
        }

        if (parsed > LottoStaticNumber.MAXIMUM_NUMBER.value()) {
            throw new IllegalArgumentException("[ERROR] 구입 금액이 너무 큽니다: " + input);
        }

        int amount = (int) parsed;

        if (amount < LottoStaticNumber.PRICE_PER_TICKET.value()) {
            throw new IllegalArgumentException(
                    "[ERROR] 구입 금액은 " + LottoStaticNumber.PRICE_PER_TICKET.value() + "원 이상이어야 합니다: " + amount);
        }
        if (amount % LottoStaticNumber.PRICE_PER_TICKET.value() != 0) {
            throw new IllegalArgumentException(
                    "[ERROR] 구입 금액은 " + LottoStaticNumber.PRICE_PER_TICKET.value() + "원 단위여야 합니다: " + amount);
        }
    }

    private static void nullCheck(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 빈 입력입니다.");
        }
    }
}
