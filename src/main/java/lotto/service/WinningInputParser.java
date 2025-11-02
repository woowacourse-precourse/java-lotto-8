package lotto.service;

import lotto.support.NumberRules;

import java.util.*;
import java.util.stream.Collectors;

public final class WinningInputParser {

    private WinningInputParser() {}

    public static List<Integer> parseWinning(final String input) {
        List<Integer> numbers = parseNumbers(input);
        NumberRules.validateSize(numbers);
        NumberRules.validateRange(numbers);
        NumberRules.validateNoDuplicates(numbers);
        return numbers;
    }

    public static int parseBonus(final String input, final List<Integer> winning) {
        int bonus = parseSingleNumber(input);
        NumberRules.validateRange(List.of(bonus));
        NumberRules.validateBonusNotDuplicated(bonus, winning);
        return bonus;
    }

    private static List<Integer> parseNumbers(final String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    private static int parseSingleNumber(final String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }
}
